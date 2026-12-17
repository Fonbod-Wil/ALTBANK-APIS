package org.altbankapi.k48.guarantee.dto.request;

import lombok.*;

/** Query parameters / command for the guarantee module. Columns from TBLCAUTION. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CautionFilter {

    /** TBLCAUTION.CODAGE */
    private String branchCode;

    /** TBLCAUTION.CODCLT */
    private String customerCode;

    /** TBLCAUTION.ETAT */
    private String status;

    /** TBLCAUTION.REFTYPECAUTION */
    private String typeReference;
}
