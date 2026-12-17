package org.altbankapi.k48.customer.dto.response;

import lombok.*;

/** Response DTO for the customer module. Main source: VUE_CLIENT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerSummaryDto {

    /** VUE_CLIENT.CODMUT */
    private String customerCode;

    /** VUE_CLIENT.NOMPRENOM */
    private String fullName;

    /** VUE_CLIENT.TYPEMUT */
    private String customerType;

    /** VUE_CLIENT.STATUT */
    private String status;

    /** VUE_CLIENT.CODAGE */
    private String branchCode;

    /** VUE_CLIENT.CODGEST */
    private String managerCode;

    /** VUE_CLIENT.PHONE1CLT */
    private String phone;

    /** VUE_CLIENT.E_MAILCLT */
    private String email;
}
