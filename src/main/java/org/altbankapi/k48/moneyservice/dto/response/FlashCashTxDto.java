package org.altbankapi.k48.moneyservice.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the moneyservice module. Main source: FLASH_CASH. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashCashTxDto {

    /** FLASH_CASH.NUMFC */
    private String number;

    /** FLASH_CASH.REFTYPEFC */
    private String typeReference;

    /** FLASH_CASH.COUPFC */
    private String coupon;

    /** FLASH_CASH.VALCOUPFC */
    private BigDecimal couponValue;

    /** FLASH_CASH.CODDEV */
    private String currencyCode;

    /** FLASH_CASH.CODAGE */
    private String branchCode;

    /** FLASH_CASH.CODAGE_PAIE */
    private String payingBranchCode;

    /** FLASH_CASH.ETATACTFC */
    private String status;

    /** FLASH_CASH.DTEAPPRO */
    private LocalDateTime supplyDate;

    /** FLASH_CASH.DTEVENTE */
    private LocalDateTime saleDate;

    /** FLASH_CASH.DTEREMB */
    private LocalDateTime redemptionDate;

    /** FLASH_CASH.DTEOPPO */
    private LocalDateTime oppositionDate;
}
