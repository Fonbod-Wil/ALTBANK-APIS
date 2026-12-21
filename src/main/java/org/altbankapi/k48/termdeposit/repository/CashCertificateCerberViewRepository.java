package org.altbankapi.k48.termdeposit.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.termdeposit.entity.view.CashCertificateCerberView;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JdbcClient repository for {@link CashCertificateCerberView}: cash certificates as seen by the regulatory schema (ALTCERBER.VUE_BONCAISSE).
 *
 * <ul>
 *   <li>Source: ALTCERBER.VUE_BONCAISSE (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: regulatory reporting (cash certificates)</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class CashCertificateCerberViewRepository {

    private static final String FROM = "ALTCERBER.VUE_BONCAISSE";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            NUMCPTE, INTCPTE, REFEVENEMENT, REFPERIODE, DATEEMISBONCAISSE, DATEECHBC, MONTANTBON,
            CODEAGENCE""";

    private static final String DEFAULT_ORDER = "REFPERIODE, NUMCPTE";

    private final JdbcClient jdbc;

    /** Cash certificates of one reporting period, optionally restricted to a branch. */
    public List<CashCertificateCerberView> findByPeriod(String refperiode, String codeagence) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("REFPERIODE", refperiode)
                .eq("CODEAGENCE", codeagence);
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, DEFAULT_ORDER, CashCertificateCerberView.class);
    }
}
