package org.altbankapi.k48.customer.dto.request;

import lombok.*;

/** Query parameters / command for the customer module. Columns from VUE_CLIENT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerFilter {

    /** VUE_CLIENT.NOMPRENOM */
    private String name;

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
}
