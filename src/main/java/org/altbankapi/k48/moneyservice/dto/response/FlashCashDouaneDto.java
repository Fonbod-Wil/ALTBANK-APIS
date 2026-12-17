package org.altbankapi.k48.moneyservice.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the moneyservice module. Main source: BK_FLASH_CASH_DOUANE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashCashDouaneDto {

    /** BK_FLASH_CASH_DOUANE.NUMFCD */
    private String number;

    /** BK_FLASH_CASH_DOUANE.CODAGE */
    private String branchCode;

    /** BK_FLASH_CASH_DOUANE.ETAT_FCD */
    private String status;

    /** BK_FLASH_CASH_DOUANE.ETATPRE_FCD */
    private String previousStatus;

    /** BK_FLASH_CASH_DOUANE.VALEUR_FCD */
    private BigDecimal value;

    /** BK_FLASH_CASH_DOUANE.CODDEV */
    private String currencyCode;

    /** BK_FLASH_CASH_DOUANE.DTESIT_FCD */
    private LocalDateTime statusDate;

    /** BK_FLASH_CASH_DOUANE.REFOPE_FCD */
    private String operationReference;
}
