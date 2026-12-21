package org.altbankapi.k48.moneyservice.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.moneyservice.dto.request.FlashCashFilter;
import org.altbankapi.k48.moneyservice.entity.view.FlashCashStockView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Map;

/**
 * JdbcClient repository for {@link FlashCashStockView}: Flash Cash stock lines (VUE_STOCK_FC).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_STOCK_FC (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: FlashCashStockDto</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class FlashCashStockViewRepository {

    private static final String FROM = "VUE_STOCK_FC";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            CODBANK, CODAGE, EMETTEUR, REFTYPEFC, COUPFC, VALCOUPFC, CODDEV, NUMFC, ETATINITFC,
            ETATACTFC, DTE_APP_REP, DTEVENTE, DTEREMB""";

    private static final String DEFAULT_ORDER = "CODAGE, REFTYPEFC, COUPFC, NUMFC";

    /** API sort property to column; anything else is rejected. */
    private static final Map<String, String> SORTABLE = Map.ofEntries(
            Map.entry("numfc", "NUMFC"),
            Map.entry("dtevente", "DTEVENTE"),
            Map.entry("dteAppRep", "DTE_APP_REP"),
            Map.entry("valcoupfc", "VALCOUPFC"));

    private final JdbcClient jdbc;

    /** Filtered, paged stock list; status is the current state (ETATACTFC). */
    public Page<FlashCashStockView> search(FlashCashFilter filter, Pageable pageable) {
        FlashCashFilter f = filter == null ? new FlashCashFilter() : filter;
        SqlFilter where = SqlFilter.create()
                .eq("CODAGE", f.getBranchCode())
                .eq("ETATACTFC", f.getStatus())
                .eq("CODDEV", f.getCurrencyCode());
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, FlashCashStockView.class);
    }
}
