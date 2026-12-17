package org.altbankapi.k48.termdeposit.dto.request;

import lombok.*;

/** Query parameters / command for the termdeposit module. Columns from DAT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TermDepositFilter {

    /** DAT.CODAGE */
    private String branchCode;

    /** DAT.CODCLIENT */
    private String customerCode;

    /** DAT.ETATDAT */
    private String status;

    /** DAT.CODDEV */
    private String currencyCode;
}
