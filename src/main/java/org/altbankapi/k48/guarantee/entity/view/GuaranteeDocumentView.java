package org.altbankapi.k48.guarantee.entity.view;

import lombok.*;

/**
 * Row model for ALTBANK.VUE_GARANTIE_DOC (view, 6 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeDocumentView {

    /** VUE_GARANTIE_DOC.NUMGAR */
    private String numgar;

    /** VUE_GARANTIE_DOC.CODAGE */
    private String codage;

    /** VUE_GARANTIE_DOC.CODDOC */
    private String coddoc;

    /** VUE_GARANTIE_DOC.REFDOC */
    private String refdoc;

    /** VUE_GARANTIE_DOC.CODTYPEDOC */
    private String codtypedoc;

    /** VUE_GARANTIE_DOC.LIBTYPEDOC */
    private String libtypedoc;
}
