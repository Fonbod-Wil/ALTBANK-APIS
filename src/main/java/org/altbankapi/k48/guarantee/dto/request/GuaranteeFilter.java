package org.altbankapi.k48.guarantee.dto.request;

import lombok.*;

/** Query parameters / command for the guarantee module. Columns from VUE_GARANTIE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeFilter {

    /** VUE_GARANTIE.CODAGE */
    private String branchCode;

    /** VUE_GARANTIE.CODCLIENT */
    private String customerCode;

    /** VUE_GARANTIE.CODNATGAR */
    private String natureCode;

    /** VUE_GARANTIE.SITUATION */
    private String status;

    /** VUE_GARANTIE.CODDEV */
    private String currencyCode;
}
