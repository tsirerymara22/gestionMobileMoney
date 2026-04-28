package com.gmmoney.gestionMobileMoney.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "retrait")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MRetrait {
    @Id
    @Column(name = "idRet", length = 10)
    private String idRet;

    // Relation vers client
    @ManyToOne
    @JoinColumn(name = "numtel", nullable = false)
    private Mclient client;

    // Relation vers frais_recep
   /* @ManyToOne
    @JoinColumn(name = "idFraisRec", nullable = false)
    private MfraisRecep fraisRecep;*/

    @Column(name = "montant", nullable = false)
    private Integer montant;

    @Column(name = "dateRet", nullable = false)
    private LocalDateTime dateRet;

}
