package org.altbankapi.k48.cheque.dto.request;

import lombok.*;

/** Query parameters / command for the cheque module. Columns from VUE_CHEQUE_OPP. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeOppositionFilter {

    /** VUE_CHEQUE_OPP.CODAGE */
    private String branchCode;

    /** VUE_CHEQUE_OPP.NUMCPTECHQ */
    private String accountNumber;

    /** VUE_CHEQUE_OPP.CODTYPEOPPO */
    private String oppositionTypeCode;
}
