package org.altbankapi.k48.manager.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.manager.entity.view.AccountManagerView;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JdbcClient repository for {@link AccountManagerView}: account manager hierarchy (VUE_GESTIONNAIRE).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_GESTIONNAIRE (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ManagerDto (hierarchy)</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class AccountManagerViewRepository {

    private static final String FROM = "VUE_GESTIONNAIRE";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            CODGEST, NOM, CODGEST_PARENT""";

    private static final String DEFAULT_ORDER = "NOM, CODGEST";

    private final JdbcClient jdbc;

    /** All managers (bounded), by name. */
    public List<AccountManagerView> findAllOrdered() {
        SqlFilter where = SqlFilter.create();
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, DEFAULT_ORDER, AccountManagerView.class);
    }

    /** Managers reporting to one parent manager. */
    public List<AccountManagerView> findChildren(String codgestParent) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("CODGEST_PARENT", codgestParent);
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, DEFAULT_ORDER, AccountManagerView.class);
    }
}
