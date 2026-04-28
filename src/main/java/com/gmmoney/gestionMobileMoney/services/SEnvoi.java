package com.gmmoney.gestionMobileMoney.services;

import com.gmmoney.gestionMobileMoney.model.*;
import com.gmmoney.gestionMobileMoney.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SEnvoi {
    private final REnvoi envoiRepo;
    private final Rclient clientRepo;
    private final RfraisEnvoi fraisEnvoiRepo;
    private final RfraisRecep fraisRecepRepo; // ← ajouter ce repository
    private final EmailService emailService; // ← ajouter

    public List<MEnvoi> getAll() { return envoiRepo.findAll(); }

    public MEnvoi getById(String id) {
        return envoiRepo.findById(id).orElseThrow(() ->
                new RuntimeException("Envoi non trouvé : " + id));
    }

    public MEnvoi create(MEnvoi envoi) {

        // 1. Récupérer envoyeur et récepteur
        Mclient envoyeur = clientRepo.findById(envoi.getEnvoyeur().getNumtel())
                .orElseThrow(() -> new RuntimeException("Envoyeur non trouvé"));

        Mclient recepteur = clientRepo.findById(envoi.getRecepteur().getNumtel())
                .orElseThrow(() -> new RuntimeException("Récepteur non trouvé"));

        // 2. Trouver automatiquement le frais envoi selon le montant
        MfraisEnvoi fraisEnvoi = fraisEnvoiRepo.findByMontant(envoi.getMontant())
                .orElseThrow(() -> new RuntimeException(
                        "Aucun frais d'envoi trouvé pour le montant : " + envoi.getMontant()));

        // 3. Calculer total à déduire
        int totalADeduire = envoi.getMontant() + fraisEnvoi.getFrais_env();

        // 4. Calculer montant à créditer au récepteur
        int montantRecepteur = envoi.getMontant(); // par défaut

        // 4. Si envoyeur paie aussi les frais de retrait
        if (Boolean.TRUE.equals(envoi.getPayerFraisRetrait())) {
            MfraisRecep fraisRecep = fraisRecepRepo.findByMontant(envoi.getMontant())
                    .orElseThrow(() -> new RuntimeException(
                            "Aucun frais de retrait trouvé pour le montant : " + envoi.getMontant()));

            totalADeduire += fraisRecep.getFrais_rec();

            // Récepteur reçoit montant + frais retrait
            // pour qu'au retrait il récupère exactement son montant
            montantRecepteur = envoi.getMontant() + fraisRecep.getFrais_rec();
        }

        // 5. Vérifier solde suffisant
        if (envoyeur.getSolde() < totalADeduire) {
            throw new RuntimeException("Solde insuffisant. Solde actuel : "
                    + envoyeur.getSolde() + " Ar, Total nécessaire : " + totalADeduire + " Ar");
        }

        // 6. Mettre à jour les soldes
        envoyeur.setSolde(envoyeur.getSolde() - totalADeduire);
        recepteur.setSolde(recepteur.getSolde() + montantRecepteur);// ← montant + frais si payé

        clientRepo.save(envoyeur);
        clientRepo.save(recepteur);

        // 7. Sauvegarder
        envoi.setEnvoyeur(envoyeur);
        envoi.setRecepteur(recepteur);
        envoi.setDate(LocalDateTime.now());

        //return envoiRepo.save(envoi);


        MEnvoi saved = envoiRepo.save(envoi);

        // ── Notifications mail ──
        // Mail à l'envoyeur
        emailService.sendMail(
                envoyeur.getMail(),
                "Confirmation d'envoi — Mobile Money",
                "Bonjour " + envoyeur.getNom() + ",\n\n" +
                        "Vous avez envoyé " + envoi.getMontant() + " Ar" +
                        " à " + recepteur.getNom() + " (" + recepteur.getNumtel() + ").\n" +
                        "Raison : " + (envoi.getRaison() != null ? envoi.getRaison() : "—") + "\n" +
                        "Frais d'envoi déduits : " + fraisEnvoi.getFrais_env() + " Ar\n" +
                        "Nouveau solde : " + envoyeur.getSolde() + " Ar\n\n" +
                        "Merci d'utiliser Mobile Money."
        );

        // Mail au récepteur
        emailService.sendMail(
                recepteur.getMail(),
                "Réception d'argent — Mobile Money",
                "Bonjour " + recepteur.getNom() + ",\n\n" +
                        "Vous avez reçu " + envoi.getMontant() + " Ar" +
                        " de " + envoyeur.getNom() + " (" + envoyeur.getNumtel() + ").\n" +
                        "Raison : " + (envoi.getRaison() != null ? envoi.getRaison() : "—") + "\n" +
                        "Nouveau solde : " + recepteur.getSolde() + " Ar\n\n" +
                        "Merci d'utiliser Mobile Money."
        );

        return saved;
    }

    public List<MEnvoi> searchByDate(LocalDate date) {
        LocalDateTime debut = date.atStartOfDay();
        LocalDateTime fin   = date.atTime(23, 59, 59);
        return envoiRepo.findByDateBetween(debut, fin);
    }

    public List<MEnvoi> getByClient(String numtel) {
        return envoiRepo.findByEnvoyeurNumtelOrRecepteurNumtel(numtel, numtel);
    }

    public void delete(String id) { envoiRepo.deleteById(id); }
}