package org.altbankapi.k48.loan.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the loan module. Main source: CREDIT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanSummaryDto {

    /** CREDIT.REFCRED */
    private String loanReference;

    /** CREDIT.CODAGE */
    private String branchCode;

    /** CREDIT.CODDEV */
    private String currencyCode;

    /** CREDIT.CODMUT */
    private String customerCode;

    /** CREDIT.ETATCREDIT */
    private String status;

    /** CREDIT.CODTYPECRED */
    private String loanTypeCode;

    /** CREDIT.MONTACC */
    private BigDecimal approvedAmount;

    /** CREDIT.DTEACC */
    private LocalDateTime approvalDate;
}
