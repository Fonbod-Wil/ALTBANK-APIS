package org.altbankapi.k48.moneyservice.dto.request;

import lombok.*;

/** Query parameters / command for the moneyservice module. Columns from BK_FLASH_CASH_DOUANE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashCashDouaneFilter {

    /** BK_FLASH_CASH_DOUANE.CODAGE */
    private String branchCode;

    /** BK_FLASH_CASH_DOUANE.ETAT_FCD */
    private String status;
}
