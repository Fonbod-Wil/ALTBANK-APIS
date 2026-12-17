package org.altbankapi.k48.account.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.account.entity.id.LedgerEntryId;

/**
 * Maps table ALTBANK.HISTORIQUE (56 columns). PK: DTEECRITURE, CODOPE, CODAGE, NUMORDRE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "HISTORIQUE")
@Immutable
@IdClass(LedgerEntryId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LedgerEntry {

    @Id
    @Column(name = "DTEECRITURE")
    private LocalDateTime dteecriture;

    @Id
    @Column(name = "CODOPE")
    private String codope;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "NUMORDRE")
    private BigDecimal numordre;

    @Column(name = "LIBELLE")
    private String libelle;

    @Column(name = "DTEVALEUR")
    private LocalDateTime dtevaleur;

    @Column(name = "REFPIECE")
    private String refpiece;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "MONTANT_DEBIT")
    private BigDecimal montantDebit;

    @Column(name = "MONTANT_CREDIT")
    private BigDecimal montantCredit;

    @Column(name = "ECRITURE_ARRETE")
    private String ecritureArrete;

    @Column(name = "EXOECRITURE")
    private String exoecriture;

    @Column(name = "CODJN")
    private String codjn;

    @Column(name = "CODTYPEOPE")
    private String codtypeope;

    @Column(name = "CODUTI_VALIDER")
    private String codutiValider;

    @Column(name = "ETATECRITURE")
    private String etatecriture;

    @Column(name = "REFLETTRAGE")
    private String reflettrage;

    @Column(name = "COUPLELETTRAGE")
    private BigDecimal couplelettrage;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "DTEARRETE")
    private LocalDateTime dtearrete;

    @Column(name = "CODUTI_DECIDE")
    private String codutiDecide;

    @Column(name = "CODDECISION")
    private String coddecision;

    @Column(name = "CODEDERO_OPE")
    private String codederoOpe;

    @Column(name = "NUMCPTECTP")
    private String numcptectp;

    @Column(name = "CODDEVCTP")
    private String coddevctp;

    @Column(name = "LISTEOPPO")
    private String listeoppo;

    @Column(name = "LISTEOPPOCR")
    private String listeoppocr;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "NUMCPTE_BENF")
    private String numcpteBenf;

    @Column(name = "CODCLT_ORD")
    private String codcltOrd;

    @Column(name = "CODDEV_BENF")
    private String coddevBenf;

    @Column(name = "CODCLT_BENF")
    private String codcltBenf;

    @Column(name = "NOMCLT_BENF")
    private String nomcltBenf;

    @Column(name = "CODAGECTP")
    private String codagectp;

    @Column(name = "COURS_ACHAT_DEVISE")
    private BigDecimal coursAchatDevise;

    @Column(name = "COURS_VENTE_DEVISE")
    private BigDecimal coursVenteDevise;

    @Column(name = "CODAGE_ORD")
    private String codageOrd;

    @Column(name = "NUMCPTE_ORD")
    private String numcpteOrd;

    @Column(name = "CODDEV_ORD")
    private String coddevOrd;

    @Column(name = "CODPAYS")
    private String codpays;

    @Column(name = "CODMOTIF")
    private String codmotif;

    @Column(name = "NOMCLT_ORD")
    private String nomcltOrd;

    @Column(name = "CODAGE_BENF")
    private String codageBenf;

    @Column(name = "MEANSPAYMENT_NUMBER")
    private String meanspaymentNumber;

    @Column(name = "LOCAL_MERCHANT")
    private String localMerchant;

    @Column(name = "MOTIF")
    private String motif;

    @Column(name = "MEANSPAYMENT_ID")
    private String meanspaymentId;

    @Column(name = "TRANS_HEURE")
    private String transHeure;

    @Column(name = "TRANS_DATE")
    private String transDate;

    @Column(name = "BAL_BEFORE")
    private BigDecimal balBefore;

    @Column(name = "BAL_AFTER")
    private BigDecimal balAfter;

    @Column(name = "BAL_AVT")
    private BigDecimal balAvt;

    @Column(name = "OVERDUE_BALANCE")
    private BigDecimal overdueBalance;
}
