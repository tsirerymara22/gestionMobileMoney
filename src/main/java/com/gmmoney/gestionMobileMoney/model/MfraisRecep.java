package com.gmmoney.gestionMobileMoney.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "frais_recep")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MfraisRecep {
    @Id
    @Column (name = "idFraisRec")
    private String idFraisRec;

    @Column (name = "montant1r", nullable = false)
    private Integer montant1r;

    @Column (name = "montant2r", nullable = false)
    private Integer montant2r;

    @Column (name = "frais_rec", nullable = false)
    private Integer frais_rec;
}
