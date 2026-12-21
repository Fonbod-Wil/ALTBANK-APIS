package org.altbankapi.k48.guarantee.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.guarantee.dto.request.GuaranteeFilter;
import org.altbankapi.k48.guarantee.entity.view.GuaranteeView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;

/**
 * JdbcClient repository for {@link GuaranteeView}: guarantees with nature label and customer name (VUE_GARANTIE).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_GARANTIE (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: GuaranteeDto</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class GuaranteeViewRepository {

    private static final String FROM = "VUE_GARANTIE";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            NUMGAR, SITUATION, CODDEV, CODAGE, CODCLIENT, REFDOSSIER, CODNATGAR, NUMCPTE,
            CODDEVCPTE, MONTANT, DTEDEBU, DTEEXEC, RENOUVAUTO, PERIODE, CODUTI, DTEMOD, MVTSUBIT,
            CODUTI_MOD, DTECREATION, MONTANTAFF, MONTANTACT, DTELEVEE, LIBNATGAR, CODISODEV,
            NOMCLIENT""";

    private static final String DEFAULT_ORDER = "NUMGAR, CODAGE";

    /** API sort property to column; anything else is rejected. */
    private static final Map<String, String> SORTABLE = Map.ofEntries(
            Map.entry("numgar", "NUMGAR"),
            Map.entry("dtedebu", "DTEDEBU"),
            Map.entry("dteexec", "DTEEXEC"),
            Map.entry("montant", "MONTANT"),
            Map.entry("situation", "SITUATION"),
            Map.entry("codage", "CODAGE"));

    private final JdbcClient jdbc;

    /** Filtered, paged list of guarantees. */
    public Page<GuaranteeView> search(GuaranteeFilter filter, Pageable pageable) {
        GuaranteeFilter f = filter == null ? new GuaranteeFilter() : filter;
        SqlFilter where = SqlFilter.create()
                .eq("CODAGE", f.getBranchCode())
                .eq("CODCLIENT", f.getCustomerCode())
                .eq("CODNATGAR", f.getNatureCode())
                .eq("SITUATION", f.getStatus())
                .eq("CODDEV", f.getCurrencyCode());
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, GuaranteeView.class);
    }

    /** One guarantee by number and branch. */
    public Optional<GuaranteeView> findByNumgar(String numgar, String codage) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("NUMGAR", numgar)
                .eqRequired("CODAGE", codage);
        return jdbc.sql("SELECT " + COLUMNS + " FROM " + FROM + where.whereClause())
                .params(where.params()).query(GuaranteeView.class).optional();
    }
}
