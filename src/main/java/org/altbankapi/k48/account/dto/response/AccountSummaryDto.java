package org.altbankapi.k48.account.dto.response;

import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the account module. Main source: COMPTES. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountSummaryDto {

    /** COMPTES.CODAGE */
    private String branchCode;

    /** COMPTES.NUMCPTE */
    private String accountNumber;

    /** COMPTES.CODDEV */
    private String currencyCode;

    /** COMPTES.LIBCPTE */
    private String label;

    /** COMPTES.ETATCPTE */
    private String status;

    /** COMPTES.CODMUT */
    private String customerCode;

    /** COMPTES.CODPROD */
    private String productCode;

    /** COMPTES.DTE_OUVERTURE */
    private LocalDateTime openingDate;
}
