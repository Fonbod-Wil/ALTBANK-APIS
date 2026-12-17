package org.altbankapi.k48.cheque.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the cheque module. Main source: VUE_CHEQUE_OPP. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeOppositionDto {

    /** VUE_CHEQUE_OPP.NUMCHQ */
    private String chequeNumber;

    /** VUE_CHEQUE_OPP.CODBNK */
    private String bankCode;

    /** VUE_CHEQUE_OPP.CODAGE */
    private String branchCode;

    /** VUE_CHEQUE_OPP.NUMCPTECHQ */
    private String accountNumber;

    /** VUE_CHEQUE_OPP.CODDEV */
    private String currencyCode;

    /** VUE_CHEQUE_OPP.MONTCHQ */
    private BigDecimal amount;

    /** VUE_CHEQUE_OPP.SITUATIONCHQ */
    private String status;

    /** VUE_CHEQUE_OPP.SITCHQAVANTOPP */
    private String previousStatus;

    /** VUE_CHEQUE_OPP.CODTYPEOPPO */
    private String oppositionTypeCode;

    /** VUE_CHEQUE_OPP.REFCHR */
    private String chequeBookReference;

    /** VUE_CHEQUE_OPP.EMETTEUR */
    private String issuer;

    /** VUE_CHEQUE_OPP.DTESITUATION */
    private LocalDateTime statusDate;

    /** VUE_CHEQUE_OPP.DATEAPPLICATION */
    private LocalDateTime applicationDate;

    /** VUE_CHEQUE_OPP.MOTIF */
    private String reason;
}
