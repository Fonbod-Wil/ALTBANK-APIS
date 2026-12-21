package org.altbankapi.k48.cheque.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cheque.entity.view.UnpaidChapter;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JdbcClient repository for {@link UnpaidChapter}: unpaid-cheque accounting chapters (CHAP_IMPAYE).
 *
 * <ul>
 *   <li>Source: ALTBANK.CHAP_IMPAYE (table without a primary key); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ReturnedChequeDto (accounting chapters)</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class UnpaidChapterRepository {

    private static final String FROM = "CHAP_IMPAYE";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            ID, CODTYPEPAR, CODPARM, LIBELLE, CODCHAP, ID_ISLAM""";

    private static final String DEFAULT_ORDER = "CODTYPEPAR, CODPARM";

    private final JdbcClient jdbc;

    /** All rows (small parameter table). */
    public List<UnpaidChapter> findAll() {
        SqlFilter where = SqlFilter.create();
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, DEFAULT_ORDER, UnpaidChapter.class);
    }

    /** Rows of one parameter type (CODTYPEPAR). */
    public List<UnpaidChapter> findByParameterType(String codtypepar) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("CODTYPEPAR", codtypepar);
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, DEFAULT_ORDER, UnpaidChapter.class);
    }
}
