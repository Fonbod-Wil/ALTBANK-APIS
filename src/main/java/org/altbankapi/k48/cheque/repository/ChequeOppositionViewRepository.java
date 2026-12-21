package org.altbankapi.k48.cheque.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cheque.dto.request.ChequeOppositionFilter;
import org.altbankapi.k48.cheque.entity.view.ChequeOppositionView;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * JdbcClient repository for {@link ChequeOppositionView}: cheque oppositions joined with the cheque (VUE_CHEQUE_OPP).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_CHEQUE_OPP (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ChequeOppositionDto</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class ChequeOppositionViewRepository {

    private static final String FROM = "VUE_CHEQUE_OPP";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            NUMCHQ, CODBNK, MONTCHQ, SITUATIONCHQ, CODUTI, NUMCPTECHQ, CODDEV, CODAGE, TYPE_CHEQUE,
            EMETTEUR, DTEMOD, CODTYPEOPPO, DTESITUATION, REFCHR, SITCHQAVANTOPP, REFTCHR,
            NUM_DEMANDE, DATEAPPLICATION, MOTIF""";

    private static final String DEFAULT_ORDER = "NUMCHQ, CODBNK";

    /** API sort property to column; anything else is rejected. */
    private static final Map<String, String> SORTABLE = Map.ofEntries(
            Map.entry("numchq", "NUMCHQ"),
            Map.entry("dtesituation", "DTESITUATION"),
            Map.entry("dateapplication", "DATEAPPLICATION"),
            Map.entry("codage", "CODAGE"));

    private final JdbcClient jdbc;

    /** Filtered, paged list of cheques under opposition. */
    public Page<ChequeOppositionView> search(ChequeOppositionFilter filter, Pageable pageable) {
        ChequeOppositionFilter f = filter == null ? new ChequeOppositionFilter() : filter;
        SqlFilter where = SqlFilter.create()
                .eq("CODAGE", f.getBranchCode())
                .eq("NUMCPTECHQ", f.getAccountNumber())
                .eq("CODTYPEOPPO", f.getOppositionTypeCode());
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, ChequeOppositionView.class);
    }

    /** Opposition rows of one cheque (cheque number plus bank code). */
    public List<ChequeOppositionView> findByCheque(String numchq, String codbnk) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("NUMCHQ", numchq)
                .eqRequired("CODBNK", codbnk);
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, DEFAULT_ORDER, ChequeOppositionView.class);
    }
}
