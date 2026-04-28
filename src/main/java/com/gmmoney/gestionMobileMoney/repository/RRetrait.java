package com.gmmoney.gestionMobileMoney.repository;


import com.gmmoney.gestionMobileMoney.model.MRetrait;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RRetrait extends JpaRepository<MRetrait, String> {

    // Recherche par date
    List<MRetrait> findByDateRetBetween(LocalDateTime debut, LocalDateTime fin);

    // Retraits d'un client
    List<MRetrait> findByClientNumtel(String numtel);
}
