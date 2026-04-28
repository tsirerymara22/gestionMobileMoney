package com.gmmoney.gestionMobileMoney.repository;


import com.gmmoney.gestionMobileMoney.model.MEnvoi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface REnvoi extends JpaRepository<MEnvoi, String> {

    // Recherche par date (entre début et fin de journée)
    List<MEnvoi> findByDateBetween(LocalDateTime debut, LocalDateTime fin);

    // Toutes les opérations d'un client (envoyeur ou récepteur)
    List<MEnvoi> findByEnvoyeurNumtelOrRecepteurNumtel(String numEnvoyeur, String numRecepteur);
}