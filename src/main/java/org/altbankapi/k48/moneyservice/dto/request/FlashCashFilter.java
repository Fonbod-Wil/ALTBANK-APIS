package org.altbankapi.k48.moneyservice.dto.request;

import lombok.*;

/** Query parameters / command for the moneyservice module. Columns from FLASH_CASH. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashCashFilter {

    /** FLASH_CASH.CODAGE */
    private String branchCode;

    /** FLASH_CASH.ETATACTFC */
    private String status;

    /** FLASH_CASH.CODDEV */
    private String currencyCode;
}
