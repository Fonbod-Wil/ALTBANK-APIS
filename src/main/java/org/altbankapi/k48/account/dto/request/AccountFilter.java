package org.altbankapi.k48.account.dto.request;

import lombok.*;

/** Query parameters / command for the account module. Columns from COMPTES. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountFilter {

    /** COMPTES.CODAGE */
    private String branchCode;

    /** COMPTES.CODDEV */
    private String currencyCode;

    /** COMPTES.ETATCPTE */
    private String status;

    /** COMPTES.CODMUT */
    private String customerCode;

    /** COMPTES.CODPROD */
    private String productCode;
}
