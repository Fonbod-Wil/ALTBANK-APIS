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
public class CashierSessionDto {

    /** CAISSE_JOUR.CODCAIS */
    private String cashDeskCode;

    /** CAISSE_JOUR.CODAGE */
    private String branchCode;

    /** CAISSE_JOUR.DTE_COMPTABLE */
    private LocalDateTime accountingDate;

    /** CAISSE_JOUR.CODUTI_CAIS */
    private String cashierUser;

    /** CAISSE_JOUR.CODDEV */
    private String currencyCode;

    /** CAISSE_JOUR.SOLDE_VEILLE */
    private BigDecimal openingBalance;

    /** CAISSE_JOUR.SOLDE_ARRETER */
    private BigDecimal closingBalance;

    /** CAISSE_JOUR.AJUSTAGE_OK */
    private String adjustmentOk;

    /** CAISSE_JOUR.CAISSE_AJUSTEE */
    private String adjusted;

    /** CAISSE_JOUR.CAISSE_ARRETE */
    private String closed;

    /** CAISSE_JOUR.CODUTI_AJUSTE */
    private String adjustedBy;

    /** CAISSE_JOUR.CODUTI_ARRETE */
    private String closedBy;

    /** CAISSE.NOMCAIS */
    private String cashDeskName;
}
