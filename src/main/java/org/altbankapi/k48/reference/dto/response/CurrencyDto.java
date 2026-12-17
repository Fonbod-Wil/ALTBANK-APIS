package org.altbankapi.k48.reference.dto.response;

import java.math.BigDecimal;
import lombok.*;

/** Response DTO for the reference module. Main source: DEVISE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CurrencyDto {

    /** DEVISE.CODDEV */
    private String code;

    /** DEVISE.CODISODEV */
    private String isoCode;

    /** DEVISE.LIBDEV */
    private String label;

    /** DEVISE.LIBCOURTDEV */
    private String shortLabel;

    /** DEVISE.NBREDECIMALMONT */
    private BigDecimal decimals;

    /** DEVISE.TAUX_SUR_DEV_NAT */
    private BigDecimal rateToLocal;

    /** DEVISE.COMPENSABLE */
    private String clearable;
}
