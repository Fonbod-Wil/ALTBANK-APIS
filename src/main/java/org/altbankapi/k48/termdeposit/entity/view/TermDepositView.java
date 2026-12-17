package org.altbankapi.k48.termdeposit.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.VUE_DAT (view, 34 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TermDepositView {

    /** VUE_DAT.NUMDAT */
    private String numdat;

    /** VUE_DAT.PERIODEVERINTDAT */
    private String periodeverintdat;

    /** VUE_DAT.CAPITALISEINTDAT */
    private String capitaliseintdat;

    /** VUE_DAT.DTEECHDAT */
    private LocalDateTime dteechdat;

    /** VUE_DAT.MONTANT */
    private BigDecimal montant;

    /** VUE_DAT.DTEEFFETDAT */
    private LocalDateTime dteeffetdat;

    /** VUE_DAT.INTERET_PRECOMPTE */
    private String interetPrecompte;

    /** VUE_DAT.CUMULINTVERDAT */
    private BigDecimal cumulintverdat;

    /** VUE_DAT.PROVISIONNONEXTDAT */
    private String provisionnonextdat;

    /** VUE_DAT.CODDEV */
    private String coddev;

    /** VUE_DAT.DTECALCULPROVDAT */
    private LocalDateTime dtecalculprovdat;

    /** VUE_DAT.PROVPASSERDAT */
    private BigDecimal provpasserdat;

    /** VUE_DAT.NANTIDAT */
    private String nantidat;

    /** VUE_DAT.CUMULPRELEVDAT */
    private BigDecimal cumulprelevdat;

    /** VUE_DAT.CODAGE */
    private String codage;

    /** VUE_DAT.SITUATIONDAT */
    private String situationdat;

    /** VUE_DAT.CPTE_DAT */
    private String cpteDat;

    /** VUE_DAT.CPTE_DEBITER */
    private String cpteDebiter;

    /** VUE_DAT.CODDEV_CPTE_DAT */
    private String coddevCpteDat;

    /** VUE_DAT.CODDEV_CPTE_DB */
    private String coddevCpteDb;

    /** VUE_DAT.CPTE_INTERET */
    private String cpteInteret;

    /** VUE_DAT.CODDEV_INT */
    private String coddevInt;

    /** VUE_DAT.TAUX_INTERET */
    private BigDecimal tauxInteret;

    /** VUE_DAT.TAUX_PEN_INT_PRE */
    private BigDecimal tauxPenIntPre;

    /** VUE_DAT.DTEDERVERINTDAT */
    private LocalDateTime dtederverintdat;

    /** VUE_DAT.NOUVDATEECH */
    private LocalDateTime nouvdateech;

    /** VUE_DAT.PRELEVLIBDAT */
    private String prelevlibdat;

    /** VUE_DAT.NBMINJTDAT */
    private BigDecimal nbminjtdat;

    /** VUE_DAT.NBMAXJTDAT */
    private BigDecimal nbmaxjtdat;

    /** VUE_DAT.COURSJOUNALIERS */
    private BigDecimal coursjounaliers;

    /** VUE_DAT.GENERE_PROVDAT */
    private String genereProvdat;

    /** VUE_DAT.PROVPASSERDEVNAT */
    private BigDecimal provpasserdevnat;

    /** VUE_DAT.CUMLPRELEVDATDEVNAT */
    private BigDecimal cumlprelevdatdevnat;

    /** VUE_DAT.CUMLINTVERDATDEVNAT */
    private BigDecimal cumlintverdatdevnat;
}
