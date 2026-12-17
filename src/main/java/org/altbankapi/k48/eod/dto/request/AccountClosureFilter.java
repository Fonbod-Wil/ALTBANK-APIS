package org.altbankapi.k48.eod.dto.request;

import lombok.*;

/** Query parameters / command for the eod module. Columns from COND_ARRETE_COMPTE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountClosureFilter {

    /** COND_ARRETE_COMPTE.CODAGE */
    private String branchCode;

    /** COND_ARRETE_COMPTE.NUMCPTE */
    private String accountNumber;

    /** COND_ARRETE_COMPTE.CODDEV */
    private String currencyCode;
}
