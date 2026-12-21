package org.altbankapi.k48.cheque.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cheque.entity.view.ChequeBookRequestView;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * JdbcClient repository for {@link ChequeBookRequestView}: cheque book request print data (VUE_CHEQUIERDEMANDE).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_CHEQUIERDEMANDE (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ChequeBookRequestDto (printing data)</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class ChequeBookRequestViewRepository {

    private static final String FROM = "VUE_CHEQUIERDEMANDE";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            CLIENT_NAME, CLIENT_ADDRESS, NUMBER_CHECK_BOOK, NUMBER_LEAVES, COUNTRY_CODE, BANK_CODE,
            STATE_CODE, BRANCH_CODE, ACCOUNT_NO, TRANSACTION_CODE, CURRENCY_CODE, DTEDEMANDE""";

    private static final String DEFAULT_ORDER = "DTEDEMANDE";

    /** API sort property to column; anything else is rejected. */
    private static final Map<String, String> SORTABLE = Map.ofEntries(
            Map.entry("dtedemande", "DTEDEMANDE"),
            Map.entry("branchCode", "BRANCH_CODE"));

    private final JdbcClient jdbc;

    /** Requests of one account, latest first. */
    public List<ChequeBookRequestView> findByAccountNo(String accountNo) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("ACCOUNT_NO", accountNo);
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, "DTEDEMANDE DESC", ChequeBookRequestView.class);
    }

    /** Requests of one branch, paged. */
    public Page<ChequeBookRequestView> findByBranch(String branchCode, Pageable pageable) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("BRANCH_CODE", branchCode);
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, ChequeBookRequestView.class);
    }
}
