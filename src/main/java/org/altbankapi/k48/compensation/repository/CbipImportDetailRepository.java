package org.altbankapi.k48.compensation.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.compensation.dto.request.CBIPTransactionFilter;
import org.altbankapi.k48.compensation.entity.view.CbipImportDetail;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Map;

/**
 * JdbcClient repository for {@link CbipImportDetail}: CBIP import lines (HISTO_CBIP_DETAIL).
 *
 * <ul>
 *   <li>Source: ALTBANK.HISTO_CBIP_DETAIL (table without a primary key); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CBIPTransactionDto</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class CbipImportDetailRepository {

    private static final String FROM = "HISTO_CBIP_DETAIL";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            NUMERO, NUMERO_IMPORT, CODE_TYPE_TRANSACT, DATE_TRANSACT, CODE_NAT_TRANSACT,
            NUMERO_COMPTE, CLE_COMPTE, LIB_TRANSACT, DATE_VALEUR, NUMERO_EVT, MONTANT_XAF, CODDEV,
            MONTANT_EURO, SENS_OPERATION, LIB_OPERATION, LIB_COMPLEMENTAIRE, STATUT, ERREUR""";

    private static final String DEFAULT_ORDER = "NUMERO_IMPORT, NUMERO";

    /** API sort property to column; anything else is rejected. */
    private static final Map<String, String> SORTABLE = Map.ofEntries(
            Map.entry("numero", "NUMERO"),
            Map.entry("dateTransact", "DATE_TRANSACT"),
            Map.entry("dateValeur", "DATE_VALEUR"),
            Map.entry("statut", "STATUT"));

    private final JdbcClient jdbc;

    /** Filtered, paged list of CBIP transactions. */
    public Page<CbipImportDetail> search(CBIPTransactionFilter filter, Pageable pageable) {
        CBIPTransactionFilter f = filter == null ? new CBIPTransactionFilter() : filter;
        SqlFilter where = SqlFilter.create()
                .eq("NUMERO_IMPORT", f.getImportNumber())
                .eq("NUMERO_COMPTE", f.getAccountNumber())
                .eq("STATUT", f.getStatus())
                .dateRange("DATE_TRANSACT", f.getFrom(), f.getTo());
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, CbipImportDetail.class);
    }
}
