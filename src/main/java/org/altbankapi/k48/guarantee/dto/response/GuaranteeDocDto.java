package org.altbankapi.k48.guarantee.dto.response;

import lombok.*;

/** Response DTO for the guarantee module. Main source: VUE_GARANTIE_DOC. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeDocDto {

    /** VUE_GARANTIE_DOC.NUMGAR */
    private String guaranteeNumber;

    /** VUE_GARANTIE_DOC.CODAGE */
    private String branchCode;

    /** VUE_GARANTIE_DOC.CODDOC */
    private String documentCode;

    /** VUE_GARANTIE_DOC.REFDOC */
    private String documentReference;

    /** VUE_GARANTIE_DOC.CODTYPEDOC */
    private String documentTypeCode;

    /** VUE_GARANTIE_DOC.LIBTYPEDOC */
    private String documentTypeLabel;
}
