package org.altbankapi.k48.eod.repository;



import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.eod.entity.view.EodReport;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Map;



/**
 * JdbcClient repository for {@link EodReport}: end-of-day reports (EDITION_FIN_JOUR).
 *
 * <ul>
 *   <li>Source: ALTBANK.EDITION_FIN_JOUR (table without a primary key); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: EodProgramDto (printed reports)</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class EodReportRepository {

    private static final String FROM = "EDITION_FIN_JOUR";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            DTEJOUR, CODAGE, NUMORDRE, LIBETAT, NOMFICHIER""";

    private static final String DEFAULT_ORDER = "DTEJOUR, CODAGE, NUMORDRE";

    /** API sort property to column; anything else is rejected. */
    private static final Map<String, String> SORTABLE = Map.ofEntries(
            Map.entry("dtejour", "DTEJOUR"),
            Map.entry("numordre", "NUMORDRE"),
            Map.entry("codage", "CODAGE"));

    private final JdbcClient jdbc;

    /** End-of-day reports of a branch over a date range, paged. */
    public Page<EodReport> findByBranch(String codage, LocalDate from, LocalDate to, Pageable pageable) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("CODAGE", codage)
                .dateRange("DTEJOUR", from, to);
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, EodReport.class);
    }
}
