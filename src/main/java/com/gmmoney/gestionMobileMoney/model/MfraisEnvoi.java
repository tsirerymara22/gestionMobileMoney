package com.gmmoney.gestionMobileMoney.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "frais_envoi")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MfraisEnvoi {
    @Id
    @Column (name = "idFraisEnvoi")
    private String idFraisEnvoi;

    @Column (name = "montant1", nullable = false)
    private Integer montant1;

    @Column (name = "montant2", nullable = false)
    private Integer montant2;

    @Column (name = "frais_env", nullable = false)
    private Integer frais_env;
}