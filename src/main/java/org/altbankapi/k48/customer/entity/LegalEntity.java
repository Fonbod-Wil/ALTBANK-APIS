package org.altbankapi.k48.customer.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.PERSONNE_MORALE (32 columns). PK: CODMUT.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "PERSONNE_MORALE")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LegalEntity {

    @Id
    @Column(name = "CODMUT")
    private String codmut;

    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "RAISONSOCIALE")
    private String raisonsociale;

    @Column(name = "DTECREATION")
    private LocalDateTime dtecreation;

    @Column(name = "SIEGE")
    private String siege;

    @Column(name = "NUMREGCOM")
    private String numregcom;

    @Column(name = "NUMPATENTE")
    private String numpatente;

    @Column(name = "DTEVALPATPRM")
    private LocalDateTime dtevalpatprm;

    @Column(name = "CAPITAL")
    private BigDecimal capital;

    @Column(name = "ANNEECAPITALPRM")
    private LocalDateTime anneecapitalprm;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "NBREFEMME")
    private BigDecimal nbrefemme;

    @Column(name = "NBREHOMME")
    private BigDecimal nbrehomme;

    @Column(name = "CODFORJUR")
    private String codforjur;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "MONTCREDEXPPRM")
    private BigDecimal montcredexpprm;

    @Column(name = "PMEPRM")
    private String pmeprm;

    @Column(name = "SIGLEPRM")
    private String sigleprm;

    @Column(name = "OBJETSOCIALPRM")
    private String objetsocialprm;

    @Column(name = "PRINCIPALDIRPRM")
    private String principaldirprm;

    @Column(name = "INDICESTAPRM")
    private String indicestaprm;

    @Column(name = "NUMSTAPRM")
    private String numstaprm;

    @Column(name = "NOMREDUITPRM")
    private String nomreduitprm;

    @Column(name = "CHIFFRE_AFFAIRE")
    private BigDecimal chiffreAffaire;

    @Column(name = "AUTORITE_RCCM")
    private String autoriteRccm;

    @Column(name = "LIEUDEL_RCCM")
    private String lieudelRccm;

    @Column(name = "DTEETAB_RCCM")
    private LocalDateTime dteetabRccm;

    @Column(name = "INDUSTRIE")
    private String industrie;

    @Column(name = "INDUSTRIE_FINANCIERE")
    private String industrieFinanciere;

    @Column(name = "CODTAILLE")
    private BigDecimal codtaille;
}
