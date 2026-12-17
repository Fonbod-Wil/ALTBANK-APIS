package org.altbankapi.k48.comex.dto.request;

import lombok.*;

/** Query parameters / command for the comex module. Columns from TBLREMDOC. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentaryCollectionFilter {

    /** TBLREMDOC.CODAGE */
    private String branchCode;

    /** TBLREMDOC.ETATRDOC */
    private String status;

    /** TBLREMDOC.NUMCPTE */
    private String accountNumber;
}
