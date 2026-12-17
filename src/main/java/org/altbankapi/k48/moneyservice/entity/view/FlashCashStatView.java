package org.altbankapi.k48.moneyservice.entity.view;

import java.math.BigDecimal;
import lombok.*;

/**
 * Row model for ALTBANK.VUE_STAT_FC (view, 18 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashCashStatView {

    /** VUE_STAT_FC.CODAGE */
    private String codage;

    /** VUE_STAT_FC.CODBANK */
    private String codbank;

    /** VUE_STAT_FC.CODGUICHETBNK */
    private String codguichetbnk;

    /** VUE_STAT_FC.REFTYPEFC */
    private String reftypefc;

    /** VUE_STAT_FC.COUPFC */
    private String coupfc;

    /** VUE_STAT_FC.VALCOUPFC */
    private BigDecimal valcoupfc;

    /** VUE_STAT_FC.APPROV */
    private BigDecimal approv;

    /** VUE_STAT_FC.QUANTAPPROV */
    private BigDecimal quantapprov;

    /** VUE_STAT_FC.STOCK */
    private BigDecimal stock;

    /** VUE_STAT_FC.QUANTSTOCK */
    private BigDecimal quantstock;

    /** VUE_STAT_FC.VENDU */
    private BigDecimal vendu;

    /** VUE_STAT_FC.QUANTVENDU */
    private BigDecimal quantvendu;

    /** VUE_STAT_FC.OPPO */
    private BigDecimal oppo;

    /** VUE_STAT_FC.QUANTOPPO */
    private BigDecimal quantoppo;

    /** VUE_STAT_FC.REMB */
    private BigDecimal remb;

    /** VUE_STAT_FC.QUANTREMB */
    private BigDecimal quantremb;

    /** VUE_STAT_FC.REPRIS */
    private BigDecimal repris;

    /** VUE_STAT_FC.QUANTREPRIS */
    private BigDecimal quantrepris;
}
