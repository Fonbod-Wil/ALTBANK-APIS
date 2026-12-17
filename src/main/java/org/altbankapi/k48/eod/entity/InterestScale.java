package org.altbankapi.k48.eod.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.eod.entity.id.InterestScaleId;

/**
 * Maps table ALTBANK.ECHELLE_INTERET (22 columns). PK: CODAGE, REFECRITURE, DTEECRITURE, CODOPE, NUMORDRE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "ECHELLE_INTERET")
@Immutable
@IdClass(InterestScaleId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterestScale {

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "REFECRITURE")
    private BigDecimal refecriture;

    @Id
    @Column(name = "DTEECRITURE")
    private LocalDateTime dteecriture;

    @Id
    @Column(name = "CODOPE")
    private String codope;

    @Id
    @Column(name = "NUMORDRE")
    private BigDecimal numordre;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "DTE_VALEUR")
    private LocalDateTime dteValeur;

    @Column(name = "MVT_DEBIT")
    private BigDecimal mvtDebit;

    @Column(name = "MVT_CREDIT")
    private BigDecimal mvtCredit;

    @Column(name = "SOLDE")
    private BigDecimal solde;

    @Column(name = "NBRE_JOURS")
    private BigDecimal nbreJours;

    @Column(name = "TAUX_INTERET")
    private BigDecimal tauxInteret;

    @Column(name = "NBRE_DEBIT")
    private BigDecimal nbreDebit;

    @Column(name = "NBRE_CREDIT")
    private BigDecimal nbreCredit;

    @Column(name = "INTERET_DEBITEUR")
    private BigDecimal interetDebiteur;

    @Column(name = "INTERET_CREDITEUR")
    private BigDecimal interetCrediteur;

    @Column(name = "DTEJOUR")
    private LocalDateTime dtejour;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "ETATECRITURE")
    private String etatecriture;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "ORDRE_ECH")
    private BigDecimal ordreEch;
}
