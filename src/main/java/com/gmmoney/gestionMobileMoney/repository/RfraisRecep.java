package com.gmmoney.gestionMobileMoney.repository;


import com.gmmoney.gestionMobileMoney.model.MfraisRecep;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RfraisRecep extends JpaRepository<MfraisRecep, String> {
    // Chercher automatiquement le frais selon le montant
    @Query("SELECT f FROM MfraisRecep f WHERE :montant >= f.montant1r AND :montant <= f.montant2r")
    Optional<MfraisRecep> findByMontant(@Param("montant") Integer montant);
}