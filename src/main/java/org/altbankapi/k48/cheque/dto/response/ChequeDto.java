package org.altbankapi.k48.cheque.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the cheque module. Main source: CHEQUE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeDto {

    /** CHEQUE.NUMCHQ */
    private String chequeNumber;

    /** CHEQUE.CODBNK */
    private String bankCode;

    /** CHEQUE.CODAGE */
    private String branchCode;

    /** CHEQUE.CODDEV */
    private String currencyCode;

    /** CHEQUE.MONTCHQ */
    private BigDecimal amount;

    /** CHEQUE.SITUATIONCHQ */
    private String status;

    /** CHEQUE.DTESITUATION */
    private LocalDateTime statusDate;

    /** CHEQUE.TYPE_CHEQUE */
    private String chequeType;

    /** CHEQUE.NATCHQ */
    private String nature;

    /** CHEQUE.NUMCPTECHQ */
    private String accountNumber;

    /** CHEQUE.REFCHR */
    private String chequeBookReference;

    /** CHEQUE.EMETTEUR */
    private String issuer;

    /** CHEQUE.BENEFICIAIRECHQ */
    private String beneficiary;

    /** CHEQUE.NOMPORTEURCHQ */
    private String bearerName;

    /** CHEQUE.CODMOTIF */
    private String reasonCode;

    /** CHEQUE.MOTIF */
    private String reason;

    /** CHEQUE.DTECERTIF */
    private LocalDateTime certificationDate;
}
