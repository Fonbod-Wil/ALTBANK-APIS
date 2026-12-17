package org.altbankapi.k48.eod.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.eod.entity.id.ClosingEntryId;

/**
 * Maps table ALTBANK.HIST_ECRIT_ARRETE (63 columns). PK: CODOPE, CODAGE, DTE_COMPTABLE, NUMORDRE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "HIST_ECRIT_ARRETE")
@Immutable
@IdClass(ClosingEntryId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClosingEntry {

    @Id
    @Column(name = "CODOPE")
    private String codope;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "DTE_COMPTABLE")
    private LocalDateTime dteComptable;

    @Id
    @Column(name = "NUMORDRE")
    private BigDecimal numordre;

    @Column(name = "LIBOPE")
    private String libope;

    @Column(name = "CODTYPEOPE")
    private String codtypeope;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "NOM_CLIENT")
    private String nomClient;

    @Column(name = "NUM_PIECE_ID")
    private String numPieceId;

    @Column(name = "DEBIT")
    private BigDecimal debit;

    @Column(name = "CREDIT")
    private BigDecimal credit;

    @Column(name = "DTE_VALEUR")
    private LocalDateTime dteValeur;

    @Column(name = "REFPIECE")
    private String refpiece;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "EXERCICE")
    private String exercice;

    @Column(name = "ETATOPE")
    private String etatope;

    @Column(name = "DATE_DEBUT_EXO")
    private LocalDateTime dateDebutExo;

    @Column(name = "DATE_FIN_EXO")
    private LocalDateTime dateFinExo;

    @Column(name = "NUMLOT")
    private BigDecimal numlot;

    @Column(name = "CODCAIS")
    private String codcais;

    @Column(name = "CODUTI_VALIDER")
    private String codutiValider;

    @Column(name = "REFLETTRAGE")
    private String reflettrage;

    @Column(name = "CODEDERO_OPE")
    private String codederoOpe;

    @Column(name = "CODDECISION")
    private String coddecision;

    @Column(name = "CODUTI_DECIDE")
    private String codutiDecide;

    @Column(name = "ECRITURE_COM")
    private String ecritureCom;

    @Column(name = "REFVIR")
    private String refvir;

    @Column(name = "REFECHVIR")
    private String refechvir;

    @Column(name = "REFCRED")
    private String refcred;

    @Column(name = "REFAVE")
    private BigDecimal refave;

    @Column(name = "CODECHAVE")
    private BigDecimal codechave;

    @Column(name = "NUMBC")
    private String numbc;

    @Column(name = "NUMDAT")
    private String numdat;

    @Column(name = "REFCHR")
    private String refchr;

    @Column(name = "REFTCHR")
    private String reftchr;

    @Column(name = "NUMCHQ")
    private String numchq;

    @Column(name = "CODBNK")
    private String codbnk;

    @Column(name = "NUMBORDEREAU")
    private String numbordereau;

    @Column(name = "NUMDEMANDE")
    private String numdemande;

    @Column(name = "NUMDOMEFFET")
    private String numdomeffet;

    @Column(name = "REFRDOC")
    private String refrdoc;

    @Column(name = "REFECHRDOC")
    private String refechrdoc;

    @Column(name = "REFCDOC")
    private String refcdoc;

    @Column(name = "REFREGCDOC")
    private String refregcdoc;

    @Column(name = "REFEFF")
    private String refeff;

    @Column(name = "REFREGEFF")
    private String refregeff;

    @Column(name = "REFTRANS")
    private String reftrans;

    @Column(name = "REFRAP")
    private String refrap;

    @Column(name = "NUMCAUTION")
    private String numcaution;

    @Column(name = "NUMCAUTIONLEV")
    private String numcautionlev;

    @Column(name = "NUMCAUTIONANNUL")
    private String numcautionannul;

    @Column(name = "REFDEC")
    private String refdec;

    @Column(name = "REFVENTETC")
    private String refventetc;

    @Column(name = "REF_PERIODE")
    private String refPeriode;

    @Column(name = "REFMENJCAU")
    private String refmenjcau;

    @Column(name = "REFOPEMNG")
    private String refopemng;

    @Column(name = "NUMBORDFC")
    private String numbordfc;

    @Column(name = "NUMCPTECTP")
    private String numcptectp;

    @Column(name = "CODDEVCTP")
    private String coddevctp;

    @Column(name = "REFECHTRANS")
    private String refechtrans;
}
