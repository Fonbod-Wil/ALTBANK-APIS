package org.altbankapi.k48.account.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.account.entity.view.HistoricalBalanceView;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JdbcClient repository for {@link HistoricalBalanceView}: historical balance of an account (VSOLDEHISTO).
 *
 * <ul>
 *   <li>Source: ALTBANK.VSOLDEHISTO (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: StatementDto (opening balance)</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class HistoricalBalanceRepository {

    private static final String FROM = "VSOLDEHISTO";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            NUMCPTE, CODDEV, CODAGE, SOLDE_HISTO""";

    private static final String DEFAULT_ORDER = "NUMCPTE";

    private final JdbcClient jdbc;

    /** Historical balance of one account. The view exposes no date column: how its as-of date is set must be confirmed before this feeds a statement. */
    public Optional<HistoricalBalanceView> findByAccount(String numcpte, String coddev, String codage) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("NUMCPTE", numcpte)
                .eqRequired("CODDEV", coddev)
                .eqRequired("CODAGE", codage);
        return jdbc.sql("SELECT " + COLUMNS + " FROM " + FROM + where.whereClause())
                .params(where.params()).query(HistoricalBalanceView.class).optional();
    }
}
