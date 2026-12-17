package org.altbankapi.k48.cash.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the cash module. Main source: CAISSE_JOUR. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CashierPositionDto {

    /** CAISSE_JOUR.CODCAIS */
    private String cashDeskCode;

    /** CAISSE_JOUR.CODAGE */
    private String branchCode;

    /** CAISSE_JOUR.DTE_COMPTABLE */
    private LocalDateTime accountingDate;

    /** CAISSE_JOUR.CODDEV */
    private String currencyCode;

    /** CAISSE_JOUR.SOLDE_VEILLE */
    private BigDecimal openingBalance;

    /** CAISSE_JOUR.SOLDE_APPROV */
    private BigDecimal supplyBalance;

    /** CAISSE_JOUR.SOLDE_AJUSTAGE */
    private BigDecimal adjustmentBalance;

    /** CAISSE_JOUR.SOLDE_INFOR */
    private BigDecimal systemBalance;

    /** CAISSE_JOUR.SOLDE_ARRETER */
    private BigDecimal closingBalance;

    /** CAISSE_JOUR.CAISSE_ARRETE */
    private String closed;
}
