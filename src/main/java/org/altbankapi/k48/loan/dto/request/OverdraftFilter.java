package org.altbankapi.k48.loan.dto.request;

import lombok.*;

/** Query parameters / command for the loan module. Columns from DECOUVERT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OverdraftFilter {

    /** DECOUVERT.CODAGE */
    private String branchCode;

    /** DECOUVERT.NUMCPTE */
    private String accountNumber;

    /** DECOUVERT.CODDEV */
    private String currencyCode;

    /** DECOUVERT.ETATDEC */
    private String status;
}
