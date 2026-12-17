package org.altbankapi.k48.manager.entity.view;

import lombok.*;

/**
 * Row model for ALTBANK.VUE_GESTIONNAIRE (view, 3 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountManagerView {

    /** VUE_GESTIONNAIRE.CODGEST */
    private String codgest;

    /** VUE_GESTIONNAIRE.NOM */
    private String nom;

    /** VUE_GESTIONNAIRE.CODGEST_PARENT */
    private String codgestParent;
}
