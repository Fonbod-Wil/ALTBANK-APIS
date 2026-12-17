package org.altbankapi.k48.termdeposit.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.termdeposit.entity.id.CashCertificateId;

/**
 * Maps table ALTBANK.BON_DE_CAISSE (47 columns). PK: NUMBC, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "BON_DE_CAISSE")
@Immutable
@IdClass(CashCertificateId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CashCertificate {

    @Id
    @Column(name = "NUMBC")
    private String numbc;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "DTEEXECUTIONBC")
    private LocalDateTime dteexecutionbc;

    @Column(name = "DTEEFFETBC")
    private LocalDateTime dteeffetbc;

    @Column(name = "DTEECHBC")
    private LocalDateTime dteechbc;

    @Column(name = "MONTANTBC")
    private BigDecimal montantbc;

    @Column(name = "PERIODEVERINTBC")
    private String periodeverintbc;

    @Column(name = "CAPITALISEINTBC")
    private String capitaliseintbc;

    @Column(name = "ETATBC")
    private String etatbc;

    @Column(name = "DTEDERVERINTBC")
    private LocalDateTime dtederverintbc;

    @Column(name = "CUMULINTVERBC")
    private BigDecimal cumulintverbc;

    @Column(name = "CUMULTAXEPERBC")
    private BigDecimal cumultaxeperbc;

    @Column(name = "PRELEVLIBBC")
    private String prelevlibbc;

    @Column(name = "CUMULPRELEVBC")
    private BigDecimal cumulprelevbc;

    @Column(name = "PROVISIONNONEXTBC")
    private String provisionnonextbc;

    @Column(name = "DTECALCULPROVBC")
    private LocalDateTime dtecalculprovbc;

    @Column(name = "PROVPASSERBC")
    private BigDecimal provpasserbc;

    @Column(name = "SITUATIONBC")
    private String situationbc;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CPTE_DEBITER")
    private String cpteDebiter;

    @Column(name = "CODDEV_CPTE_DB")
    private String coddevCpteDb;

    @Column(name = "CPTE_INTERET")
    private String cpteInteret;

    @Column(name = "CODDEV_CPTE_INT")
    private String coddevCpteInt;

    @Column(name = "NOM_PORTEUR_BC")
    private String nomPorteurBc;

    @Column(name = "CODTBC")
    private String codtbc;

    @Column(name = "MODECALINTBC")
    private String modecalintbc;

    @Column(name = "BCNOMINATIF")
    private String bcnominatif;

    @Column(name = "BCNANTI")
    private String bcnanti;

    @Column(name = "TAUX_INTERETBC")
    private BigDecimal tauxInteretbc;

    @Column(name = "INTERET_PRECOMPTE")
    private String interetPrecompte;

    @Column(name = "COMMISSION")
    private BigDecimal commission;

    @Column(name = "TAXE")
    private BigDecimal taxe;

    @Column(name = "DTECOMPTABLE")
    private LocalDateTime dtecomptable;

    @Column(name = "NBMINJBC")
    private BigDecimal nbminjbc;

    @Column(name = "NBMAXJBC")
    private BigDecimal nbmaxjbc;

    @Column(name = "CODCLIENT")
    private String codclient;

    @Column(name = "TAUXPEN_INTPRE")
    private BigDecimal tauxpenIntpre;

    @Column(name = "DTENOUVELECH")
    private LocalDateTime dtenouvelech;

    @Column(name = "ETATTRAITEMENTBC")
    private String etattraitementbc;

    @Column(name = "PROVPASSERDEVNAT")
    private BigDecimal provpasserdevnat;

    @Column(name = "COURSJOURS")
    private BigDecimal coursjours;

    @Column(name = "CUMULINTVERSDEVNAT")
    private BigDecimal cumulintversdevnat;

    @Column(name = "CUMULPRELEVDEVNAT")
    private BigDecimal cumulprelevdevnat;

    @Column(name = "SITUATIONBC_PRE")
    private String situationbcPre;
}
