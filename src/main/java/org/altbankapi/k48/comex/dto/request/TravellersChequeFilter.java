package org.altbankapi.k48.comex.dto.request;

import lombok.*;

/** Query parameters / command for the comex module. Columns from TBLTRAVELCHEQUE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TravellersChequeFilter {

    /** TBLTRAVELCHEQUE.CODAGE */
    private String branchCode;

    /** TBLTRAVELCHEQUE.ETATTC */
    private String status;

    /** TBLTRAVELCHEQUE.CODDEV */
    private String currencyCode;
}
