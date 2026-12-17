package org.altbankapi.k48.comex.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the comex module. Main source: TBLTRAVELCHEQUE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TravellersChequeDto {

    /** TBLTRAVELCHEQUE.NUMTC */
    private String number;

    /** TBLTRAVELCHEQUE.CODAGE */
    private String branchCode;

    /** TBLTRAVELCHEQUE.CODORGTC */
    private String issuerCode;

    /** TBLTRAVELCHEQUE.ETATTC */
    private String status;

    /** TBLTRAVELCHEQUE.ETATPRETC */
    private String previousStatus;

    /** TBLTRAVELCHEQUE.VALTC */
    private BigDecimal value;

    /** TBLTRAVELCHEQUE.CODDEV */
    private String currencyCode;

    /** TBLTRAVELCHEQUE.DTESITTC */
    private LocalDateTime statusDate;

    /** TBLTRAVELCHEQUE.REFAPPROTC */
    private String supplyReference;

    /** TBLTRAVELCHEQUE.REFVENTETC */
    private String saleReference;

    /** TBLTRAVELCHEQUE.REFACHATTC */
    private String purchaseReference;

    /** TBLTRAVELCHEQUE.CODCAIS */
    private String cashDeskCode;
}
