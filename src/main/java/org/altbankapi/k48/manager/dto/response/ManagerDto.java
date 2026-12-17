package org.altbankapi.k48.manager.dto.response;

import java.math.BigDecimal;
import lombok.*;

/** Response DTO for the manager module. Main source: GESTIONNAIRE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ManagerDto {

    /** GESTIONNAIRE.CODGEST */
    private String code;

    /** GESTIONNAIRE.NOM */
    private String name;

    /** GESTIONNAIRE.MAIL */
    private String email;

    /** GESTIONNAIRE.TELEPHONE */
    private String phone;

    /** GESTIONNAIRE.CODAGE */
    private String branchCode;

    /** GESTIONNAIRE.CODUTI */
    private String userCode;

    /** GESTIONNAIRE.MNT_MAX_AUTO */
    private BigDecimal maxAuthorisedAmount;

    /** GESTIONNAIRE.MNT_LIM_AUTO */
    private BigDecimal authorisationLimit;

    /** GESTIONNAIRE.MNT_FOR_PROV */
    private BigDecimal provisionLimit;

    /** GESTIONNAIRE.MNT_FOR_PESC */
    private BigDecimal discountLimit;
}
