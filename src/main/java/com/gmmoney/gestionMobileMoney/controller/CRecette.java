package com.gmmoney.gestionMobileMoney.controller;


import com.gmmoney.gestionMobileMoney.repository.REnvoi;
import com.gmmoney.gestionMobileMoney.repository.RRetrait;
import com.gmmoney.gestionMobileMoney.repository.RfraisEnvoi;
import com.gmmoney.gestionMobileMoney.repository.RfraisRecep;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/recette")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class CRecette {

    private final REnvoi envoiRepo;
    private final RRetrait retraitRepo;
    private final RfraisEnvoi fraisEnvoiRepo;
    private final RfraisRecep fraisRecepRepo;

    @GetMapping
    public Map<String, Object> getRecetteTotal() {

        // 1. Calculer total frais d'envoi
        // Pour chaque envoi → trouver le frais correspondant selon le montant
        long totalFraisEnvoi = envoiRepo.findAll().stream()
                .mapToLong(envoi -> {
                    return fraisEnvoiRepo.findAll().stream()
                            .filter(f -> envoi.getMontant() >= f.getMontant1()
                                    && envoi.getMontant() <= f.getMontant2())
                            .mapToLong(f -> f.getFrais_env())
                            .findFirst()
                            .orElse(0L);
                })
                .sum();

        // 2. Calculer total frais de retrait
        // Pour chaque retrait → trouver le frais correspondant selon le montant
        long totalFraisRetrait = retraitRepo.findAll().stream()
                .mapToLong(retrait -> {
                    return fraisRecepRepo.findAll().stream()
                            .filter(f -> retrait.getMontant() >= f.getMontant1r()
                                    && retrait.getMontant() <= f.getMontant2r())
                            .mapToLong(f -> f.getFrais_rec())
                            .findFirst()
                            .orElse(0L);
                })
                .sum();

        // 3. Total général
        long totalGeneral = totalFraisEnvoi + totalFraisRetrait;

        Map<String, Object> result = new HashMap<>();
        result.put("totalFraisEnvoi",   totalFraisEnvoi);
        result.put("totalFraisRetrait", totalFraisRetrait);
        result.put("totalGeneral",      totalGeneral);
        result.put("nombreEnvois",      envoiRepo.count());
        result.put("nombreRetraits",    retraitRepo.count());

        return result;
    }
}
