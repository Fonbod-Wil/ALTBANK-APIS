package org.altbankapi.k48.manager.dto.request;

import lombok.*;

/** Query parameters / command for the manager module. Columns from GESTIONNAIRE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ManagerFilter {

    /** GESTIONNAIRE.CODAGE */
    private String branchCode;

    /** GESTIONNAIRE.NOM */
    private String name;
}
