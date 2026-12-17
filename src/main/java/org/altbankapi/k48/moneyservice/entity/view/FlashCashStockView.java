package org.altbankapi.k48.moneyservice.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.VUE_STOCK_FC (view, 13 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashCashStockView {

    /** VUE_STOCK_FC.CODBANK */
    private String codbank;

    /** VUE_STOCK_FC.CODAGE */
    private String codage;

    /** VUE_STOCK_FC.EMETTEUR */
    private String emetteur;

    /** VUE_STOCK_FC.REFTYPEFC */
    private String reftypefc;

    /** VUE_STOCK_FC.COUPFC */
    private String coupfc;

    /** VUE_STOCK_FC.VALCOUPFC */
    private BigDecimal valcoupfc;

    /** VUE_STOCK_FC.CODDEV */
    private String coddev;

    /** VUE_STOCK_FC.NUMFC */
    private String numfc;

    /** VUE_STOCK_FC.ETATINITFC */
    private String etatinitfc;

    /** VUE_STOCK_FC.ETATACTFC */
    private String etatactfc;

    /** VUE_STOCK_FC.DTE_APP_REP */
    private LocalDateTime dteAppRep;

    /** VUE_STOCK_FC.DTEVENTE */
    private LocalDateTime dtevente;

    /** VUE_STOCK_FC.DTEREMB */
    private LocalDateTime dteremb;
}
