package org.altbankapi.k48.cheque.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the cheque module. Main source: CHEQUIER. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeBookDto {

    /** CHEQUIER.REFCHR */
    private String reference;

    /** CHEQUIER.CODAGE */
    private String branchCode;

    /** CHEQUIER.MINNUMCHQ */
    private String firstChequeNumber;

    /** CHEQUIER.MAXNUMCHQ */
    private String lastChequeNumber;

    /** CHEQUIER.SITUATIONCHR */
    private String status;

    /** CHEQUIER.REFTCHR */
    private String typeReference;

    /** CHEQUIER.NATCHR */
    private String nature;

    /** CHEQUIER.NUMCPTEPER */
    private String accountNumber;

    /** CHEQUIER.CODDEV */
    private String currencyCode;

    /** CHEQUIER.DTEPERSOCHR */
    private LocalDateTime personalisationDate;

    /** CHEQUIER.DTEREMISECHR */
    private LocalDateTime deliveryDate;

    /** CHEQUIER.FRAISREMISECHR */
    private BigDecimal deliveryFee;

    /** CHEQUIER.TAXEREMISECHR */
    private BigDecimal deliveryTax;

    /** CHEQUIER.NUM_DEMANDE */
    private String requestNumber;
}
