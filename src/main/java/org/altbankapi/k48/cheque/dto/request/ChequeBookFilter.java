package org.altbankapi.k48.cheque.dto.request;

import lombok.*;

/** Query parameters / command for the cheque module. Columns from CHEQUIER. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeBookFilter {

    /** CHEQUIER.CODAGE */
    private String branchCode;

    /** CHEQUIER.NUMCPTEPER */
    private String accountNumber;

    /** CHEQUIER.SITUATIONCHR */
    private String status;
}
