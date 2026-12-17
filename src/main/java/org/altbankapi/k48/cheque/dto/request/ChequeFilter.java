package org.altbankapi.k48.cheque.dto.request;

import lombok.*;

/** Query parameters / command for the cheque module. Columns from CHEQUE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeFilter {

    /** CHEQUE.CODAGE */
    private String branchCode;

    /** CHEQUE.NUMCPTECHQ */
    private String accountNumber;

    /** CHEQUE.CODDEV */
    private String currencyCode;

    /** CHEQUE.SITUATIONCHQ */
    private String status;

    /** CHEQUE.CODBNK */
    private String bankCode;
}
