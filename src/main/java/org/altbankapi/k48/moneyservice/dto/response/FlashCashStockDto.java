package org.altbankapi.k48.moneyservice.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the moneyservice module. Main source: VUE_STOCK_FC. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashCashStockDto {

    /** VUE_STOCK_FC.NUMFC */
    private String number;

    /** VUE_STOCK_FC.REFTYPEFC */
    private String typeReference;

    /** VUE_STOCK_FC.COUPFC */
    private String coupon;

    /** VUE_STOCK_FC.VALCOUPFC */
    private BigDecimal couponValue;

    /** VUE_STOCK_FC.CODDEV */
    private String currencyCode;

    /** VUE_STOCK_FC.CODAGE */
    private String branchCode;

    /** VUE_STOCK_FC.CODBANK */
    private String bankCode;

    /** VUE_STOCK_FC.EMETTEUR */
    private String issuer;

    /** VUE_STOCK_FC.ETATINITFC */
    private String initialStatus;

    /** VUE_STOCK_FC.ETATACTFC */
    private String currentStatus;

    /** VUE_STOCK_FC.DTEVENTE */
    private LocalDateTime saleDate;

    /** VUE_STOCK_FC.DTEREMB */
    private LocalDateTime redemptionDate;
}
