package org.altbankapi.k48.cheque.dto.request;

import lombok.*;

/** Query parameters / command for the cheque module. Columns from DEMANDE_CHEQUIER. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeBookRequestFilter {

    /** DEMANDE_CHEQUIER.CODAGE */
    private String branchCode;

    /** DEMANDE_CHEQUIER.NUMCPTE */
    private String accountNumber;

    /** DEMANDE_CHEQUIER.ETATDEM */
    private String status;
}
