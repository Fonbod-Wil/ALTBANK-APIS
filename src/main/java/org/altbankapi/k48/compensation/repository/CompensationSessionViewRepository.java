package org.altbankapi.k48.compensation.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.compensation.dto.request.CompensationSessionFilter;
import org.altbankapi.k48.compensation.entity.view.CompensationSessionView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Map;

/**
 * JdbcClient repository for {@link CompensationSessionView}: clearing sessions with currency ISO code (VUE_COMPENSATION).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_COMPENSATION (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CompensationSessionDto</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class CompensationSessionViewRepository {

    private static final String FROM = "VUE_COMPENSATION";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            DTECOMPENSE, CODAGE, CODDEV, MONT_CHQ_PRE, MONT_CHQ_REC, MONT_EFF_PRE, MONT_EFF_REC,
            MONT_VIREMENT_PRE, MONT_VIREMENT_REC, SOLDEBC, NBRE_CHQ_PRE, NBRE_CHQ_REC,
            NBRE_EFF_PRE, NBRE_EFF_REC, NBRE_VIR_PRE, NBRE_VIR_REC, TYPECOMPENS, ETATCOMP, DTEMOD,
            CODUTI, MVTSUBIT, CODISODEV""";

    private static final String DEFAULT_ORDER = "DTECOMPENSE, CODAGE, CODDEV, TYPECOMPENS";

    /** API sort property to column; anything else is rejected. */
    private static final Map<String, String> SORTABLE = Map.ofEntries(
            Map.entry("dtecompense", "DTECOMPENSE"),
            Map.entry("codage", "CODAGE"),
            Map.entry("coddev", "CODDEV"));

    private final JdbcClient jdbc;

    /** Filtered, paged list of clearing sessions. */
    public Page<CompensationSessionView> search(CompensationSessionFilter filter, Pageable pageable) {
        CompensationSessionFilter f = filter == null ? new CompensationSessionFilter() : filter;
        SqlFilter where = SqlFilter.create()
                .eq("CODAGE", f.getBranchCode())
                .eq("CODDEV", f.getCurrencyCode())
                .eq("TYPECOMPENS", f.getClearingType())
                .eq("ETATCOMP", f.getStatus())
                .dateRange("DTECOMPENSE", f.getFrom(), f.getTo());
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, CompensationSessionView.class);
    }
}
