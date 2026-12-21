package org.altbankapi.k48.guarantee.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.guarantee.entity.view.GuaranteeDocumentView;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JdbcClient repository for {@link GuaranteeDocumentView}: documents of a guarantee with their type label (VUE_GARANTIE_DOC).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_GARANTIE_DOC (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: GuaranteeDocDto</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class GuaranteeDocumentViewRepository {

    private static final String FROM = "VUE_GARANTIE_DOC";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            NUMGAR, CODAGE, CODDOC, REFDOC, CODTYPEDOC, LIBTYPEDOC""";

    private static final String DEFAULT_ORDER = "NUMGAR, CODAGE, CODDOC";

    private final JdbcClient jdbc;

    /** Documents of one guarantee. */
    public List<GuaranteeDocumentView> findByGuarantee(String numgar, String codage) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("NUMGAR", numgar)
                .eqRequired("CODAGE", codage);
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, "CODDOC", GuaranteeDocumentView.class);
    }
}
