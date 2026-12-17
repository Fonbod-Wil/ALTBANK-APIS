package org.altbankapi.k48.comex.dto.request;

import lombok.*;

/** Query parameters / command for the comex module. Columns from TBLEFFETLIBRE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillFilter {

    /** TBLEFFETLIBRE.CODAGE */
    private String branchCode;

    /** TBLEFFETLIBRE.ETATEFF */
    private String status;

    /** TBLEFFETLIBRE.NUMCPTE */
    private String accountNumber;
}
