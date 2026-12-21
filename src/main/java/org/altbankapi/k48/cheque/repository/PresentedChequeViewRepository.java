package org.altbankapi.k48.cheque.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cheque.entity.view.PresentedChequeView;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Map;

/**
 * JdbcClient repository for {@link PresentedChequeView}: presented cheques totals per clearing day (CHEQUEPRESENTER).
 *
 * <ul>
 *   <li>Source: ALTBANK.CHEQUEPRESENTER (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ChequeRemittanceDto (presented totals)</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class PresentedChequeViewRepository {

    private static final String FROM = "CHEQUEPRESENTER";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            CODAGE, CODDEV, CODBNK, CODGUICHET, DTECOMPENSATION, SORTCHQ, TYPECOMPENS,
            ENVOI_TELCOMPENS, NOMBRE, MONTTOTAL""";

    private static final String DEFAULT_ORDER = "DTECOMPENSATION, CODAGE, CODDEV, CODBNK, CODGUICHET";

    /** API sort property to column; anything else is rejected. */
    private static final Map<String, String> SORTABLE = Map.ofEntries(
            Map.entry("dtecompensation", "DTECOMPENSATION"),
            Map.entry("codage", "CODAGE"),
            Map.entry("coddev", "CODDEV"));

    private final JdbcClient jdbc;

    /** Presented-cheque totals of a branch, optionally by currency, over a clearing-date range. */
    public Page<PresentedChequeView> findByBranch(String codage, String coddev, LocalDate from, LocalDate to, Pageable pageable) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("CODAGE", codage)
                .eq("CODDEV", coddev)
                .dateRange("DTECOMPENSATION", from, to);
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, PresentedChequeView.class);
    }
}
