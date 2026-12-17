package org.altbankapi.k48.reference.dto.response;

import lombok.*;

/** Response DTO for the reference module. Main source: PAYS. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CountryDto {

    /** PAYS.CODPAYS */
    private String code;

    /** PAYS.CODISOPAYS */
    private String isoCode;

    /** PAYS.LIBCOURT */
    private String shortLabel;

    /** PAYS.NOMPAYS */
    private String name;

    /** PAYS.NOM_NATIONALITE */
    private String nationality;
}
