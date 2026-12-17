package org.altbankapi.k48.user.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.UTILISATEUR (18 columns). PK: CODUTI.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 * MOTPASSE is deliberately not mapped. Do not add it.
 */
@Entity
@Table(name = "UTILISATEUR")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BankUser {

    @Id
    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "NOM")
    private String nom;

    @Column(name = "DTECREATION")
    private LocalDateTime dtecreation;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "GESTIONNAIRE")
    private String gestionnaire;

    @Column(name = "OUVRIR_AGENCE")
    private String ouvrirAgence;

    @Column(name = "DECISIONNAIRE")
    private String decisionnaire;

    @Column(name = "SUSPENDU")
    private String suspendu;

    @Column(name = "DTEDEBSUSPENSION")
    private LocalDateTime dtedebsuspension;

    @Column(name = "DTEFINSUSPENSION")
    private LocalDateTime dtefinsuspension;

    @Column(name = "CONNECTER")
    private String connecter;

    @Column(name = "LANGUE")
    private String langue;

    @Column(name = "POIDSSIGNUTI")
    private String poidssignuti;

    @Column(name = "CODUTI_CREA")
    private String codutiCrea;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "CODAGEDFT")
    private String codagedft;

    @Column(name = "CODCLIENT")
    private String codclient;
}
