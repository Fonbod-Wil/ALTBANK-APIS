package org.altbankapi.k48.account.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.account.entity.id.AccountId;

/**
 * Maps table ALTBANK.COMPTES (63 columns). PK: NUMCPTE, CODDEV, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "COMPTES")
@Immutable
@IdClass(AccountId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Account {

    @Id
    @Column(name = "NUMCPTE")
    private String numcpte;

    @Id
    @Column(name = "CODDEV")
    private String coddev;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "LIBCPTE")
    private String libcpte;

    @Column(name = "ETATCPTE")
    private String etatcpte;

    @Column(name = "TAXECPTE")
    private String taxecpte;

    @Column(name = "PERIODE_ARRETE")
    private String periodeArrete;

    @Column(name = "MONTANT_RESERVE")
    private BigDecimal montantReserve;

    @Column(name = "CPTE_APURER")
    private String cpteApurer;

    @Column(name = "SOLDE_COMPTABLE")
    private BigDecimal soldeComptable;

    @Column(name = "SOLDE_JOURNALIER")
    private BigDecimal soldeJournalier;

    @Column(name = "CUMUL_CREDIT")
    private BigDecimal cumulCredit;

    @Column(name = "CUMUL_DEBIT")
    private BigDecimal cumulDebit;

    @Column(name = "DTE_OUVERTURE")
    private LocalDateTime dteOuverture;

    @Column(name = "DTE_ARRETE")
    private LocalDateTime dteArrete;

    @Column(name = "DTE_DERNIER_CRED")
    private LocalDateTime dteDernierCred;

    @Column(name = "DTE_DERNIER_DEB")
    private LocalDateTime dteDernierDeb;

    @Column(name = "DTE_DERNIER_MVT")
    private LocalDateTime dteDernierMvt;

    @Column(name = "DTE_FERMTURE")
    private LocalDateTime dteFermture;

    @Column(name = "DTE_ECH_DECOUVERT")
    private LocalDateTime dteEchDecouvert;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MONT_DECOUVERT")
    private BigDecimal montDecouvert;

    @Column(name = "DECOUVERT_ACCORDE")
    private String decouvertAccorde;

    @Column(name = "MOTIF_FERMETURE")
    private String motifFermeture;

    @Column(name = "NUMFICHMOD")
    private String numfichmod;

    @Column(name = "CODMUT")
    private String codmut;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "MONTPREVERS")
    private BigDecimal montprevers;

    @Column(name = "SENS_MOUVEMENT")
    private String sensMouvement;

    @Column(name = "PERIODAGIOS")
    private String periodagios;

    @Column(name = "CODCHAP")
    private String codchap;

    @Column(name = "DTE_DEBUT_DECOUVERT")
    private LocalDateTime dteDebutDecouvert;

    @Column(name = "MONTANT_AGIOS")
    private BigDecimal montantAgios;

    @Column(name = "SENS_COMPTE")
    private String sensCompte;

    @Column(name = "REPORT_A_NOUVEAU")
    private String reportANouveau;

    @Column(name = "SENS_OPPO")
    private String sensOppo;

    @Column(name = "APPARTENANCE")
    private String appartenance;

    @Column(name = "CODUTI_CLOTURE")
    private String codutiCloture;

    @Column(name = "LIVRET_GARDE")
    private String livretGarde;

    @Column(name = "REFCONDARRETE")
    private String refcondarrete;

    @Column(name = "LETTRAGE")
    private String lettrage;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "CODNATCPTE")
    private String codnatcpte;

    @Column(name = "SOLDE_INITIAL")
    private BigDecimal soldeInitial;

    @Column(name = "CODCHAP_O")
    private String codchapO;

    @Column(name = "CPTE_ARRETER")
    private String cpteArreter;

    @Column(name = "RACCPTE")
    private String raccpte;

    @Column(name = "CLECPTE")
    private String clecpte;

    @Column(name = "CODPROD")
    private String codprod;

    @Column(name = "CODGEST")
    private String codgest;

    @Column(name = "MONT_DERNIER_CRED")
    private BigDecimal montDernierCred;

    @Column(name = "MONT_DERNIER_DEB")
    private BigDecimal montDernierDeb;

    @Column(name = "DTE_DERNIER_SOLDE_CR")
    private LocalDateTime dteDernierSoldeCr;

    @Column(name = "DERNER_SOLDE_CREDITEUR")
    private BigDecimal dernerSoldeCrediteur;

    @Column(name = "REPORT_FIELD1")
    private String reportField1;

    @Column(name = "REPORT_FIELD2")
    private String reportField2;

    @Column(name = "REPORT_FIELD3")
    private String reportField3;

    @Column(name = "REPORT_FIELD4")
    private String reportField4;

    @Column(name = "MONT_DECUTI")
    private BigDecimal montDecuti;

    @Column(name = "AN_CODCHAP")
    private String anCodchap;

    @Column(name = "AN_NUMCPTE")
    private String anNumcpte;

    @Column(name = "MAJ")
    private BigDecimal maj;
}
