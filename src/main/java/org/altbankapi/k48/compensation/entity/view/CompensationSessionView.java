package org.altbankapi.k48.compensation.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.VUE_COMPENSATION (view, 22 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompensationSessionView {

    /** VUE_COMPENSATION.DTECOMPENSE */
    private LocalDateTime dtecompense;

    /** VUE_COMPENSATION.CODAGE */
    private String codage;

    /** VUE_COMPENSATION.CODDEV */
    private String coddev;

    /** VUE_COMPENSATION.MONT_CHQ_PRE */
    private BigDecimal montChqPre;

    /** VUE_COMPENSATION.MONT_CHQ_REC */
    private BigDecimal montChqRec;

    /** VUE_COMPENSATION.MONT_EFF_PRE */
    private BigDecimal montEffPre;

    /** VUE_COMPENSATION.MONT_EFF_REC */
    private BigDecimal montEffRec;

    /** VUE_COMPENSATION.MONT_VIREMENT_PRE */
    private BigDecimal montVirementPre;

    /** VUE_COMPENSATION.MONT_VIREMENT_REC */
    private BigDecimal montVirementRec;

    /** VUE_COMPENSATION.SOLDEBC */
    private BigDecimal soldebc;

    /** VUE_COMPENSATION.NBRE_CHQ_PRE */
    private BigDecimal nbreChqPre;

    /** VUE_COMPENSATION.NBRE_CHQ_REC */
    private BigDecimal nbreChqRec;

    /** VUE_COMPENSATION.NBRE_EFF_PRE */
    private BigDecimal nbreEffPre;

    /** VUE_COMPENSATION.NBRE_EFF_REC */
    private BigDecimal nbreEffRec;

    /** VUE_COMPENSATION.NBRE_VIR_PRE */
    private BigDecimal nbreVirPre;

    /** VUE_COMPENSATION.NBRE_VIR_REC */
    private BigDecimal nbreVirRec;

    /** VUE_COMPENSATION.TYPECOMPENS */
    private String typecompens;

    /** VUE_COMPENSATION.ETATCOMP */
    private String etatcomp;

    /** VUE_COMPENSATION.DTEMOD */
    private LocalDateTime dtemod;

    /** VUE_COMPENSATION.CODUTI */
    private String coduti;

    /** VUE_COMPENSATION.MVTSUBIT */
    private String mvtsubit;

    /** VUE_COMPENSATION.CODISODEV */
    private String codisodev;
}
