package org.altbankapi.k48.loan.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.loan.entity.id.LoanId;

/**
 * Maps table ALTBANK.CREDIT (70 columns). PK: REFCRED, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "CREDIT")
@Immutable
@IdClass(LoanId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Loan {

    @Id
    @Column(name = "REFCRED")
    private String refcred;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "MOTIF")
    private String motif;

    @Column(name = "MONTSOLLICITE")
    private BigDecimal montsollicite;

    @Column(name = "NBR_ECHEANCE_SOL")
    private BigDecimal nbrEcheanceSol;

    @Column(name = "PERIODICITE_ECH")
    private String periodiciteEch;

    @Column(name = "APPORTFINANCIER")
    private BigDecimal apportfinancier;

    @Column(name = "APPORTNATURE")
    private BigDecimal apportnature;

    @Column(name = "REF_PIECE_VER")
    private String refPieceVer;

    @Column(name = "DECISIONCOMITE")
    private String decisioncomite;

    @Column(name = "DECISIONCLIENT")
    private String decisionclient;

    @Column(name = "CPTE_PRINCIPAL")
    private String cptePrincipal;

    @Column(name = "CPTE_ENG_PRET")
    private String cpteEngPret;

    @Column(name = "CPTE_ENG_REM")
    private String cpteEngRem;

    @Column(name = "CPTE_IMPAYE")
    private String cpteImpaye;

    @Column(name = "ETATCREDIT")
    private String etatcredit;

    @Column(name = "DETTE_MB")
    private BigDecimal detteMb;

    @Column(name = "DETTE_AUTRE")
    private BigDecimal detteAutre;

    @Column(name = "DETTE_BAN")
    private BigDecimal detteBan;

    @Column(name = "DTE_COMITE")
    private LocalDateTime dteComite;

    @Column(name = "OBSCOMITE")
    private String obscomite;

    @Column(name = "CODCOMITE")
    private String codcomite;

    @Column(name = "DTEJOUR")
    private LocalDateTime dtejour;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODACT")
    private String codact;

    @Column(name = "CODMUT")
    private String codmut;

    @Column(name = "CODTYPECRED")
    private String codtypecred;

    @Column(name = "DTEACC")
    private LocalDateTime dteacc;

    @Column(name = "MONTACC")
    private BigDecimal montacc;

    @Column(name = "NBRE_ECHEANCE_ACC")
    private BigDecimal nbreEcheanceAcc;

    @Column(name = "MONTASSURANCE")
    private BigDecimal montassurance;

    @Column(name = "CODTYPEOPE")
    private String codtypeope;

    @Column(name = "DTECOMPTABLE")
    private LocalDateTime dtecomptable;

    @Column(name = "COMMISSION")
    private BigDecimal commission;

    @Column(name = "TAXECOMM")
    private BigDecimal taxecomm;

    @Column(name = "NOMBRE_DIFF_SOL")
    private BigDecimal nombreDiffSol;

    @Column(name = "MONTANT_MISE_PLACE")
    private BigDecimal montantMisePlace;

    @Column(name = "CPTE_ATT_IMP")
    private String cpteAttImp;

    @Column(name = "DIFFERE_ACC")
    private BigDecimal differeAcc;

    @Column(name = "DTEDERETAT")
    private LocalDateTime dtederetat;

    @Column(name = "REFSRC")
    private String refsrc;

    @Column(name = "TAUX_INTERET")
    private BigDecimal tauxInteret;

    @Column(name = "CPTE_ENGAUTO")
    private String cpteEngauto;

    @Column(name = "CPTE_ENGPRE")
    private String cpteEngpre;

    @Column(name = "CPTE_INDISP")
    private String cpteIndisp;

    @Column(name = "DTEDERDEBLO")
    private LocalDateTime dtederdeblo;

    @Column(name = "DTEDERECH")
    private LocalDateTime dtederech;

    @Column(name = "DTEFIRSTECH")
    private LocalDateTime dtefirstech;

    @Column(name = "CODDEV_CR")
    private String coddevCr;

    @Column(name = "NUMCPTE_CREANCE")
    private String numcpteCreance;

    @Column(name = "NUMCPTE_INTECHUS")
    private String numcpteIntechus;

    @Column(name = "CPTE_TAXINTECHUS")
    private String cpteTaxintechus;

    @Column(name = "NUMCPTE_INTCOURRUS")
    private String numcpteIntcourrus;

    @Column(name = "NUMCPTE_COMECHUES")
    private String numcpteComechues;

    @Column(name = "CPTE_TAXCOMECHUES")
    private String cpteTaxcomechues;

    @Column(name = "NUMCPTE_PROVISION")
    private String numcpteProvision;

    @Column(name = "DOSSIER_COMPLET")
    private String dossierComplet;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "ID_COUNTERPART")
    private BigDecimal idCounterpart;

    @Column(name = "ID_GRADE")
    private BigDecimal idGrade;

    @Column(name = "RISK_WEIGHT")
    private BigDecimal riskWeight;

    @Column(name = "ID_INSTITUT")
    private BigDecimal idInstitut;

    @Column(name = "REFERENCE_CIR")
    private String referenceCir;

    @Column(name = "CODNATENG")
    private String codnateng;

    @Column(name = "ID_NATENG")
    private BigDecimal idNateng;

    @Column(name = "ANCODTYPECRED")
    private String ancodtypecred;
}
