package org.altbankapi.k48.cheque.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.VUE_REMISECHQ (view, 40 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeRemittanceView {

    /** VUE_REMISECHQ.NUMBORDEREAU */
    private String numbordereau;

    /** VUE_REMISECHQ.CODAGE */
    private String codage;

    /** VUE_REMISECHQ.TYPEREMISE */
    private String typeremise;

    /** VUE_REMISECHQ.CPTE_EN_CLIENT */
    private String cpteEnClient;

    /** VUE_REMISECHQ.CPTE_CREDITER */
    private String cpteCrediter;

    /** VUE_REMISECHQ.CODDEV_REM */
    private String coddevRem;

    /** VUE_REMISECHQ.NUMCHQ */
    private String numchq;

    /** VUE_REMISECHQ.CODBNK */
    private String codbnk;

    /** VUE_REMISECHQ.CODGUICHET */
    private String codguichet;

    /** VUE_REMISECHQ.ACCVISUEL */
    private String accvisuel;

    /** VUE_REMISECHQ.CODMOTIF */
    private String codmotif;

    /** VUE_REMISECHQ.REFDEACC */
    private String refdeacc;

    /** VUE_REMISECHQ.MONTANT */
    private BigDecimal montant;

    /** VUE_REMISECHQ.NUMCPTE */
    private String numcpte;

    /** VUE_REMISECHQ.CODDEV */
    private String coddev;

    /** VUE_REMISECHQ.CPTE_MVT */
    private String cpteMvt;

    /** VUE_REMISECHQ.BENEFICIAIRE */
    private String beneficiaire;

    /** VUE_REMISECHQ.NATCHQ */
    private String natchq;

    /** VUE_REMISECHQ.DATERETOURCHQ */
    private LocalDateTime dateretourchq;

    /** VUE_REMISECHQ.CODDEST */
    private String coddest;

    /** VUE_REMISECHQ.CODTYPOPE */
    private String codtypope;

    /** VUE_REMISECHQ.CODAGDEST */
    private String codagdest;

    /** VUE_REMISECHQ.CODOPE */
    private String codope;

    /** VUE_REMISECHQ.DTECOMPTABLE */
    private LocalDateTime dtecomptable;

    /** VUE_REMISECHQ.EMETTEUR */
    private String emetteur;

    /** VUE_REMISECHQ.DTECOMPENSATION */
    private LocalDateTime dtecompensation;

    /** VUE_REMISECHQ.ETAPECPTABILISATION */
    private String etapecptabilisation;

    /** VUE_REMISECHQ.PRESENTER */
    private String presenter;

    /** VUE_REMISECHQ.CODDEV_MVT */
    private String coddevMvt;

    /** VUE_REMISECHQ.CODBNK_EMET */
    private String codbnkEmet;

    /** VUE_REMISECHQ.CPTA_SUSPEND */
    private String cptaSuspend;

    /** VUE_REMISECHQ.TYPECOMPENS */
    private String typecompens;

    /** VUE_REMISECHQ.ENVOI_TELCOMPENS */
    private String envoiTelcompens;

    /** VUE_REMISECHQ.ETATCHQ */
    private String etatchq;

    /** VUE_REMISECHQ.SORTCHQ */
    private String sortchq;

    /** VUE_REMISECHQ.DTE_PRESENTATION */
    private LocalDateTime dtePresentation;

    /** VUE_REMISECHQ.NATCHQBC */
    private BigDecimal natchqbc;

    /** VUE_REMISECHQ.CODDERO */
    private String coddero;

    /** VUE_REMISECHQ.LISTEOPPOCR */
    private String listeoppocr;

    /** VUE_REMISECHQ.LISTEOPPO */
    private String listeoppo;
}
