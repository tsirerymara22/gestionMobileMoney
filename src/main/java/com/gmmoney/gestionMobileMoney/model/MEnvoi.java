package com.gmmoney.gestionMobileMoney.model;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "envoi")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MEnvoi {
    @Id
    @Column (name = "idEnv", length = 10)
    private String idEnv;

    // Relation vers client (envoyeur)
    @ManyToOne
    @JoinColumn (name = "numEnvoyeur", nullable = false)
    private Mclient envoyeur;

    // Relation vers client (récepteur)
    @ManyToOne
    @JoinColumn(name = "numRecepteur", nullable = false)
    private Mclient recepteur;

    // Relation vers frais_envoi
    /*@ManyToOne
    @JoinColumn(name = "idFraisEnvoi", nullable = false)
    private MfraisEnvoi fraisEnvoi;*/

    @Column (name = "montant", nullable = false)
    private Integer montant;

    @Column (name = "date", nullable = false)
    private LocalDateTime date;

    @Column (name = "payer_frais_retrait", nullable = false)
    private Boolean payerFraisRetrait = false;

    @Column (name = "raison", length = 255)
    private String raison;
}
