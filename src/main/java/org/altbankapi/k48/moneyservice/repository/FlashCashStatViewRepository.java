package org.altbankapi.k48.moneyservice.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.moneyservice.entity.view.FlashCashStatView;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JdbcClient repository for {@link FlashCashStatView}: Flash Cash statistics per branch, bank and coupon (VUE_STAT_FC).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_STAT_FC (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: FlashCashStockDto (statistics)</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class FlashCashStatViewRepository {

    private static final String FROM = "VUE_STAT_FC";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            CODAGE, CODBANK, CODGUICHETBNK, REFTYPEFC, COUPFC, VALCOUPFC, APPROV, QUANTAPPROV,
            STOCK, QUANTSTOCK, VENDU, QUANTVENDU, OPPO, QUANTOPPO, REMB, QUANTREMB, REPRIS,
            QUANTREPRIS""";

    private static final String DEFAULT_ORDER = "CODAGE, REFTYPEFC, COUPFC";

    private final JdbcClient jdbc;

    /** Statistics of one branch. */
    public List<FlashCashStatView> findByBranch(String codage) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("CODAGE", codage);
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, DEFAULT_ORDER, FlashCashStatView.class);
    }

    /** Statistics of every branch (bounded aggregate view). */
    public List<FlashCashStatView> findAllStats() {
        SqlFilter where = SqlFilter.create();
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, DEFAULT_ORDER, FlashCashStatView.class);
    }
}
