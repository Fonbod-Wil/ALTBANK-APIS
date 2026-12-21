package org.altbankapi.k48.termdeposit.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.termdeposit.entity.view.TermDepositView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;

/**
 * JdbcClient repository for {@link TermDepositView}: term deposits view (VUE_DAT).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_DAT (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: TermDepositDto</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class TermDepositViewRepository {

    private static final String FROM = "VUE_DAT";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            NUMDAT, PERIODEVERINTDAT, CAPITALISEINTDAT, DTEECHDAT, MONTANT, DTEEFFETDAT,
            INTERET_PRECOMPTE, CUMULINTVERDAT, PROVISIONNONEXTDAT, CODDEV, DTECALCULPROVDAT,
            PROVPASSERDAT, NANTIDAT, CUMULPRELEVDAT, CODAGE, SITUATIONDAT, CPTE_DAT, CPTE_DEBITER,
            CODDEV_CPTE_DAT, CODDEV_CPTE_DB, CPTE_INTERET, CODDEV_INT, TAUX_INTERET,
            TAUX_PEN_INT_PRE, DTEDERVERINTDAT, NOUVDATEECH, PRELEVLIBDAT, NBMINJTDAT, NBMAXJTDAT,
            COURSJOUNALIERS, GENERE_PROVDAT, PROVPASSERDEVNAT, CUMLPRELEVDATDEVNAT,
            CUMLINTVERDATDEVNAT""";

    private static final String DEFAULT_ORDER = "NUMDAT, CODAGE";

    /** API sort property to column; anything else is rejected. */
    private static final Map<String, String> SORTABLE = Map.ofEntries(
            Map.entry("numdat", "NUMDAT"),
            Map.entry("dteechdat", "DTEECHDAT"),
            Map.entry("dteeffetdat", "DTEEFFETDAT"),
            Map.entry("montant", "MONTANT"));

    private final JdbcClient jdbc;

    /** One term deposit by number and branch. */
    public Optional<TermDepositView> findByNumdat(String numdat, String codage) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("NUMDAT", numdat)
                .eqRequired("CODAGE", codage);
        return jdbc.sql("SELECT " + COLUMNS + " FROM " + FROM + where.whereClause())
                .params(where.params()).query(TermDepositView.class).optional();
    }

    /** Term deposits of one branch, paged. */
    public Page<TermDepositView> findByBranch(String codage, Pageable pageable) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("CODAGE", codage);
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, TermDepositView.class);
    }
}
