package com.gmmoney.gestionMobileMoney.repository;


import com.gmmoney.gestionMobileMoney.model.MfraisEnvoi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RfraisEnvoi extends JpaRepository<MfraisEnvoi, String> {
    // Chercher automatiquement le frais selon le montant
    @Query("SELECT f FROM MfraisEnvoi f WHERE :montant >= f.montant1 AND :montant <= f.montant2")
    Optional<MfraisEnvoi> findByMontant(@Param("montant") Integer montant);
}
