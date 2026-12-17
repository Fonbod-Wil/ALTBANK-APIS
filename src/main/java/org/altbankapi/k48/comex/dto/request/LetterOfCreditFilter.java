package org.altbankapi.k48.comex.dto.request;

import lombok.*;

/** Query parameters / command for the comex module. Columns from TBLCREDOC. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LetterOfCreditFilter {

    /** TBLCREDOC.CODAGE */
    private String branchCode;

    /** TBLCREDOC.ETATCDOC */
    private String status;

    /** TBLCREDOC.NUMCPTE */
    private String accountNumber;

    /** TBLCREDOC.CODDEVCDOC */
    private String currencyCode;
}
