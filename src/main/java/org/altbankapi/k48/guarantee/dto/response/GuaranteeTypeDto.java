package org.altbankapi.k48.guarantee.dto.response;

import java.math.BigDecimal;
import lombok.*;

/** Response DTO for the guarantee module. Main source: NATURE_GARANTI. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeTypeDto {

    /** NATURE_GARANTI.CODNATGAR */
    private String natureCode;

    /** NATURE_GARANTI.DESIGNATION */
    private String label;

    /** NATURE_GARANTI.TYPNATGAR */
    private String natureType;

    /** NATURE_GARANTI.PROVENANCE */
    private String origin;

    /** NATURE_GARANTI.MULTIGAR */
    private String multiple;

    /** NATURE_GARANTI.CODTYPEDOS */
    private String fileTypeCode;

    /** NATURE_GARANTI.TAUXDEDCREANCE */
    private BigDecimal deductionRate;
}
