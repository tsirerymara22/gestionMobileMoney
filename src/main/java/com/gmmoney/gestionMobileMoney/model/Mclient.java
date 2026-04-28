package com.gmmoney.gestionMobileMoney.model;

import jakarta.persistence.*;
import lombok.*;

@Entity                        // Dit à JPA : "cette classe = une table en BDD"
@Table(name = "client")       // Nom exact de la table en BDD
@Data                          // Lombok : génère getters, setters, toString, equals
@NoArgsConstructor             // Lombok : génère constructeur vide → Student()
@AllArgsConstructor            // Lombok : génère constructeur avec tous les champs

public class Mclient {
    @Id
    @Column (name = "numtel", length = 10)
    private String numtel;

    @Column (name = "nom", nullable = false, length = 80)
    private String nom;

    @Column (name = "sexe", nullable = false, length = 7)
    private  String sexe;

    @Column (name = "age", nullable = false)
    private Integer age;

    @Column (name = "solde", nullable = false)
    private Integer solde = 0;

    @Column (name = "mail", nullable = false, unique = true, length = 80)
    private String mail;

}
