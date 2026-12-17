package org.altbankapi.k48.loan.dto.request;

import lombok.*;

/** Query parameters / command for the loan module. Columns from CREDIT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanFilter {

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
}
