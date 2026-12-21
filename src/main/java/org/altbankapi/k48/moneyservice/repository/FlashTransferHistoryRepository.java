package org.altbankapi.k48.moneyservice.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.moneyservice.entity.view.FlashTransferHistory;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * JdbcClient repository for {@link FlashTransferHistory}: archived Flash transfer ids (HT_BQ_DB_FLASH_TRANSFERT).
 *
 * <ul>
 *   <li>Source: ALTBANK.HT_BQ_DB_FLASH_TRANSFERT (table without a primary key); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: FlashTransferDto (history check)</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class FlashTransferHistoryRepository {

    private static final String FROM = "HT_BQ_DB_FLASH_TRANSFERT";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            TRANS_ID""";

    private static final String DEFAULT_ORDER = "TRANS_ID";

    private final JdbcClient jdbc;

    /** History rows of one transfer id (empty when the transfer was not archived). */
    public List<FlashTransferHistory> findByTransId(BigDecimal transId) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("TRANS_ID", transId);
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, DEFAULT_ORDER, FlashTransferHistory.class);
    }
}
