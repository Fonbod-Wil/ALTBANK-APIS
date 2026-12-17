package org.altbankapi.k48.reference.dto.response;

import lombok.*;

/** Response DTO for the reference module. Main source: VILLE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TownDto {

    /** VILLE.CODVIL */
    private String code;

    /** VILLE.NOMVIL */
    private String name;

    /** VILLE.CODPAYS */
    private String countryCode;
}
