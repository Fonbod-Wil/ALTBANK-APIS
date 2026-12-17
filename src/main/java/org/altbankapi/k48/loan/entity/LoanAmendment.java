package org.altbankapi.k48.loan.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.loan.entity.id.LoanAmendmentId;

/**
 * Maps table ALTBANK.AVENANT (63 columns). PK: REFAVE, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "AVENANT")
@Immutable
@IdClass(LoanAmendmentId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanAmendment {

    @Id
    @Column(name = "REFAVE")
    private BigDecimal refave;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "MONTAVE")
    private BigDecimal montave;

    @Column(name = "ETATAVE")
    private String etatave;

    @Column(name = "NB_ECHEANCE")
    private BigDecimal nbEcheance;

    @Column(name = "DURE_ECHEANCE")
    private String dureEcheance;

    @Column(name = "DTEDEBUT_ECH")
    private LocalDateTime dtedebutEch;

    @Column(name = "TAUX_INTERET")
    private BigDecimal tauxInteret;

    @Column(name = "DTECREATION")
    private LocalDateTime dtecreation;

    @Column(name = "REFCRED")
    private String refcred;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "TYPEPLANAMOR")
    private String typeplanamor;

    @Column(name = "CODTYPEOPE")
    private String codtypeope;

    @Column(name = "MODE_GES_DIFFERE")
    private String modeGesDiffere;

    @Column(name = "ECHEANCE_FIN_MOIS")
    private String echeanceFinMois;

    @Column(name = "NOMBRE_DIFFERE")
    private BigDecimal nombreDiffere;

    @Column(name = "TAUX_TVA")
    private BigDecimal tauxTva;

    @Column(name = "INTERET_CAPITALISE")
    private BigDecimal interetCapitalise;

    @Column(name = "TAXE_CAPITALISE")
    private BigDecimal taxeCapitalise;

    @Column(name = "DTE_DERNIERE_ECH")
    private LocalDateTime dteDerniereEch;

    @Column(name = "CODUTI_MP")
    private String codutiMp;

    @Column(name = "NUM_ORDRE")
    private BigDecimal numOrdre;

    @Column(name = "CODOPE")
    private String codope;

    @Column(name = "ECH_DEBUT_REPART")
    private BigDecimal echDebutRepart;

    @Column(name = "ECH_FIN_REPART")
    private BigDecimal echFinRepart;

    @Column(name = "TAUXCOMMENG")
    private BigDecimal tauxcommeng;

    @Column(name = "DTEDERETAT")
    private LocalDateTime dtederetat;

    @Column(name = "DTEDEBUTEFFEC_ECH")
    private LocalDateTime dtedebuteffecEch;

    @Column(name = "TYPEOPE")
    private String typeope;

    @Column(name = "MONTPROV")
    private BigDecimal montprov;

    @Column(name = "DTEDERCALPROV")
    private LocalDateTime dtedercalprov;

    @Column(name = "DTE_FINPERDIFF")
    private LocalDateTime dteFinperdiff;

    @Column(name = "MONTPROV_DEVNAT")
    private BigDecimal montprovDevnat;

    @Column(name = "DIFFCAP_REGL")
    private String diffcapRegl;

    @Column(name = "PERIODE_DIFF")
    private String periodeDiff;

    @Column(name = "GRACIER_DIFF")
    private String gracierDiff;

    @Column(name = "REFAVEPERE")
    private BigDecimal refavepere;

    @Column(name = "MONTTOT_ECH")
    private BigDecimal monttotEch;

    @Column(name = "DTEDEBDIFF")
    private LocalDateTime dtedebdiff;

    @Column(name = "COMENG_ETALEE")
    private String comengEtalee;

    @Column(name = "TOTAL_TAXECOMENG")
    private BigDecimal totalTaxecomeng;

    @Column(name = "INTERET_DIFFERE_PAYE")
    private BigDecimal interetDifferePaye;

    @Column(name = "TAUX_PROV")
    private BigDecimal tauxProv;

    @Column(name = "PROV_EXTOURNE")
    private String provExtourne;

    @Column(name = "DTE_DER_PAYEMENT")
    private LocalDateTime dteDerPayement;

    @Column(name = "CODCLAPRT")
    private String codclaprt;

    @Column(name = "TAXE_INT_DIFFERE_PAYE")
    private BigDecimal taxeIntDifferePaye;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "TEG")
    private BigDecimal teg;

    @Column(name = "LASTEST_AMOUND_PAID")
    private BigDecimal lastestAmoundPaid;

    @Column(name = "INTDIF_COURRUS")
    private BigDecimal intdifCourrus;

    @Column(name = "DTE_DERECH_APPELLE")
    private LocalDateTime dteDerechAppelle;

    @Column(name = "DTE_OLDEST_UNPAID")
    private LocalDateTime dteOldestUnpaid;

    @Column(name = "TAXE_INTDIF_COURRUS")
    private BigDecimal taxeIntdifCourrus;

    @Column(name = "TOTAL_INTERET")
    private BigDecimal totalInteret;

    @Column(name = "TOTAL_TAXEINTERET")
    private BigDecimal totalTaxeinteret;

    @Column(name = "TAXECOM")
    private BigDecimal taxecom;

    @Column(name = "COMMISSION")
    private BigDecimal commission;

    @Column(name = "TOTAL_COMENG")
    private BigDecimal totalComeng;

    @Column(name = "DTE_NEXT_ECH")
    private LocalDateTime dteNextEch;
}
