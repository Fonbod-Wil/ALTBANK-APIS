package org.altbankapi.k48.transfer.dto.request;

import lombok.*;

/** Query parameters / command for the transfer module. Columns from VIREMENT_PERMANENT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StandingOrderFilter {

    /** VIREMENT_PERMANENT.CODAGE */
    private String branchCode;

    /** VIREMENT_PERMANENT.ETAT_VIREMENT */
    private String status;
}
