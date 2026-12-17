package org.altbankapi.k48.customer.dto.response;

import java.math.BigDecimal;
import lombok.*;

/** Response DTO for the customer module. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RelatedPartyDto {

    /** CODCLIENT */
    private String customerCode;

    /** SPOUSE, DIRECTOR, SHAREHOLDER, BENEFICIARY, GUARDIAN */
    private String relationType;

    /** ID_TIERS_(null_for_shareholders) */
    private BigDecimal partyId;

    /** BK_ACTIONNAIRE.REFACTIONNAIRE */
    private String shareholderReference;

    /** BK_ACTIONNAIRE.NOM */
    private String name;

    /** BK_ACTIONNAIRE.ADRESSE */
    private String address;

    /** BK_ACTIONNAIRE.CODPAYS */
    private String countryCode;

    /** BK_ACTIONNAIRE.NBREPART */
    private BigDecimal numberOfShares;

    /** BK_ACTIONNAIRE.VALEURPART */
    private BigDecimal shareValue;

    /** BK_ACTIONNAIRE.FONCTION */
    private String position;

    /** BK_DIRIGEANT.DIRECTOR */
    private String director;
}
