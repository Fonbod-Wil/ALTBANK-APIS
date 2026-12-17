package org.altbankapi.k48.termdeposit.dto.request;

import lombok.*;

/** Query parameters / command for the termdeposit module. Columns from BON_DE_CAISSE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CashCertificateFilter {

    /** BON_DE_CAISSE.CODAGE */
    private String branchCode;

    /** BON_DE_CAISSE.CODCLIENT */
    private String customerCode;

    /** BON_DE_CAISSE.ETATBC */
    private String status;

    /** BON_DE_CAISSE.CODDEV */
    private String currencyCode;
}
