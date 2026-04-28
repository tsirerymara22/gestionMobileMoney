package com.gmmoney.gestionMobileMoney.services;

import com.gmmoney.gestionMobileMoney.model.Mclient;
import com.gmmoney.gestionMobileMoney.model.MEnvoi;
import com.gmmoney.gestionMobileMoney.model.MRetrait;
import com.gmmoney.gestionMobileMoney.repository.RRetrait;
import com.gmmoney.gestionMobileMoney.repository.REnvoi;
import com.gmmoney.gestionMobileMoney.repository.Rclient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor

public class Sclient {
    private final Rclient clientRepository;
    private final REnvoi envoiRepo;
    private final RRetrait retraitRepo;

    public List<Mclient> getAllClient() {

        return clientRepository.findAll();
    }

    public Mclient getClientById(String numtel) {
        return clientRepository.findById(numtel)
                .orElseThrow(() -> new RuntimeException("Client non trouvé : " + numtel));
    }

    public Mclient createClient(Mclient clients) {

        return clientRepository.save(clients);
    }
    public Mclient updateClient(String numtel, Mclient details) {
        Mclient clients = getClientById(numtel);

        clients.setNom(details.getNom());
        clients.setSexe(details.getSexe());
        clients.setAge(details.getAge());
        clients.setSolde(details.getSolde());
        clients.setMail(details.getMail());
        return clientRepository.save(clients);
    }

    public void deleteClient(String numtel) {
        // Vérifier s'il a des envois (comme envoyeur ou récepteur)
        List<MEnvoi> envois = envoiRepo
                .findByEnvoyeurNumtelOrRecepteurNumtel(numtel, numtel);

        // Vérifier s'il a des retraits
        List<MRetrait> retraits = retraitRepo.findByClientNumtel(numtel);

        boolean aDesEnvois   = !envois.isEmpty();
        boolean aDesRetraits = !retraits.isEmpty();

        // ── CAS 1 : envois ET retraits ──
        if (aDesEnvois && aDesRetraits) {
            throw new RuntimeException(
                    "Impossible de supprimer ce client. " +
                            "Il a " + envois.size() + " envoi(s) et " +
                            retraits.size() + " retrait(s) enregistrés."
            );
        }

        // ── CAS 2 : seulement des envois ──
        if (aDesEnvois) {
            throw new RuntimeException(
                    "Impossible de supprimer ce client. " +
                            "Il a " + envois.size() + " envoi(s) enregistré(s)."
            );
        }

        // ── CAS 3 : seulement des retraits ──
        if (aDesRetraits) {
            throw new RuntimeException(
                    "Impossible de supprimer ce client. " +
                            "Il a " + retraits.size() + " retrait(s) enregistré(s)."
            );
        }

        // ── CAS 4 : aucune opération → suppression autorisée ──
        clientRepository.deleteById(numtel);


    }

    public List<Mclient> searchClient(String keyword) {
        return clientRepository.searchByKeyword(keyword);
    }
}


