package org.altbankapi.k48.user.dto.request;

import lombok.*;

/** Query parameters / command for the user module. Columns from UTILISATEUR. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserFilter {

    /** UTILISATEUR.NOM */
    private String name;

    /** UTILISATEUR.CODAGEDFT */
    private String branchCode;

    /** UTILISATEUR.SUSPENDU */
    private String suspended;
}
