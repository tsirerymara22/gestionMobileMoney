package com.gmmoney.gestionMobileMoney.repository;

import com.gmmoney.gestionMobileMoney.model.Mclient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository

public interface Rclient extends JpaRepository<Mclient, String> {
    // Recherche par nom OU numéro de téléphone avec LIKE %...%
    @Query("SELECT c FROM Mclient c WHERE c.nom LIKE %:keyword% OR c.numtel LIKE %:keyword%")
    List<Mclient> searchByKeyword(@Param("keyword") String keyword);

}
