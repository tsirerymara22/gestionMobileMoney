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
public class SRetrait {
    private final RRetrait retraitRepo;
    private final Rclient clientRepo;
    private final RfraisRecep fraisRecepRepo;
    private final REnvoi envoiRepo;

    public List<MRetrait> getAll() { return retraitRepo.findAll(); }

    public MRetrait getById(String id) {
        return retraitRepo.findById(id).orElseThrow(() ->
                new RuntimeException("Retrait non trouvé : " + id));
    }

    public MRetrait create(MRetrait retrait) {

        // 1. Récupérer le client
        Mclient client = clientRepo.findById(retrait.getClient().getNumtel())
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));

        // 2. Trouver automatiquement le frais retrait selon le montant
        MfraisRecep frais = fraisRecepRepo.findByMontant(retrait.getMontant())
                .orElseThrow(() -> new RuntimeException(
                        "Aucun frais de retrait trouvé pour le montant : " + retrait.getMontant()));

        // 3. Calculer total → toujours déduire les frais de retrait
        //    car les frais payés par l'envoyeur ne vont PAS sur le compte du récepteur
        //    ils sont juste déduits du solde de l'envoyeur en plus
        int totalADeduire = retrait.getMontant() + frais.getFrais_rec();

        // 4. Vérifier solde suffisant
        if (client.getSolde() < totalADeduire) {
            throw new RuntimeException("Solde insuffisant. Solde actuel : "
                    + client.getSolde() + " Ar, Total nécessaire : " + totalADeduire + " Ar");
        }

        // 5. Déduire du solde
        client.setSolde(client.getSolde() - totalADeduire);
        clientRepo.save(client);

        // 6. Sauvegarder
        retrait.setClient(client);
        retrait.setDateRet(LocalDateTime.now());

        return retraitRepo.save(retrait);
    }

    public List<MRetrait> searchByDate(LocalDate date) {
        LocalDateTime debut = date.atStartOfDay();
        LocalDateTime fin   = date.atTime(23, 59, 59);
        return retraitRepo.findByDateRetBetween(debut, fin);
    }

    public List<MRetrait> getByClient(String numtel) {
        return retraitRepo.findByClientNumtel(numtel);
    }

    public void delete(String id) { retraitRepo.deleteById(id); }
}