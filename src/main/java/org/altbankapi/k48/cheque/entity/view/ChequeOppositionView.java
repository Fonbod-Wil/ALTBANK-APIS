package org.altbankapi.k48.cheque.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.VUE_CHEQUE_OPP (view, 19 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeOppositionView {

    /** VUE_CHEQUE_OPP.NUMCHQ */
    private String numchq;

    /** VUE_CHEQUE_OPP.CODBNK */
    private String codbnk;

    /** VUE_CHEQUE_OPP.MONTCHQ */
    private BigDecimal montchq;

    /** VUE_CHEQUE_OPP.SITUATIONCHQ */
    private String situationchq;

    /** VUE_CHEQUE_OPP.CODUTI */
    private String coduti;

    /** VUE_CHEQUE_OPP.NUMCPTECHQ */
    private String numcptechq;

    /** VUE_CHEQUE_OPP.CODDEV */
    private String coddev;

    /** VUE_CHEQUE_OPP.CODAGE */
    private String codage;

    /** VUE_CHEQUE_OPP.TYPE_CHEQUE */
    private String typeCheque;

    /** VUE_CHEQUE_OPP.EMETTEUR */
    private String emetteur;

    /** VUE_CHEQUE_OPP.DTEMOD */
    private LocalDateTime dtemod;

    /** VUE_CHEQUE_OPP.CODTYPEOPPO */
    private String codtypeoppo;

    /** VUE_CHEQUE_OPP.DTESITUATION */
    private LocalDateTime dtesituation;

    /** VUE_CHEQUE_OPP.REFCHR */
    private String refchr;

    /** VUE_CHEQUE_OPP.SITCHQAVANTOPP */
    private String sitchqavantopp;

    /** VUE_CHEQUE_OPP.REFTCHR */
    private String reftchr;

    /** VUE_CHEQUE_OPP.NUM_DEMANDE */
    private String numDemande;

    /** VUE_CHEQUE_OPP.DATEAPPLICATION */
    private LocalDateTime dateapplication;

    /** VUE_CHEQUE_OPP.MOTIF */
    private String motif;
}
