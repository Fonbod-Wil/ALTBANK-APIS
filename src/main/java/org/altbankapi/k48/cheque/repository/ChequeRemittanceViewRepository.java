package org.altbankapi.k48.cheque.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.cheque.dto.request.ChequeRemittanceFilter;
import org.altbankapi.k48.cheque.dto.request.ReturnedChequeFilter;
import org.altbankapi.k48.cheque.entity.view.ChequeRemittanceView;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * JdbcClient repository for {@link ChequeRemittanceView}: cheque remittances and returned cheques (VUE_REMISECHQ).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_REMISECHQ (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ChequeRemittanceDto, ReturnedChequeDto</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class ChequeRemittanceViewRepository {

    private static final String FROM = "VUE_REMISECHQ";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            NUMBORDEREAU, CODAGE, TYPEREMISE, CPTE_EN_CLIENT, CPTE_CREDITER, CODDEV_REM, NUMCHQ,
            CODBNK, CODGUICHET, ACCVISUEL, CODMOTIF, REFDEACC, MONTANT, NUMCPTE, CODDEV, CPTE_MVT,
            BENEFICIAIRE, NATCHQ, DATERETOURCHQ, CODDEST, CODTYPOPE, CODAGDEST, CODOPE,
            DTECOMPTABLE, EMETTEUR, DTECOMPENSATION, ETAPECPTABILISATION, PRESENTER, CODDEV_MVT,
            CODBNK_EMET, CPTA_SUSPEND, TYPECOMPENS, ENVOI_TELCOMPENS, ETATCHQ, SORTCHQ,
            DTE_PRESENTATION, NATCHQBC, CODDERO, LISTEOPPOCR, LISTEOPPO""";

    private static final String DEFAULT_ORDER = "NUMBORDEREAU, CODAGE, NUMCHQ, CODBNK";

    /** API sort property to column; anything else is rejected. */
    private static final Map<String, String> SORTABLE = Map.ofEntries(
            Map.entry("numbordereau", "NUMBORDEREAU"),
            Map.entry("dtecomptable", "DTECOMPTABLE"),
            Map.entry("dateretourchq", "DATERETOURCHQ"),
            Map.entry("montant", "MONTANT"),
            Map.entry("numcpte", "NUMCPTE"),
            Map.entry("codage", "CODAGE"));

    private final JdbcClient jdbc;

    /** Filtered, paged list of remitted cheques; the date range applies to the accounting date. */
    public Page<ChequeRemittanceView> search(ChequeRemittanceFilter filter, Pageable pageable) {
        ChequeRemittanceFilter f = filter == null ? new ChequeRemittanceFilter() : filter;
        SqlFilter where = SqlFilter.create()
                .eq("CODAGE", f.getBranchCode())
                .eq("NUMCPTE", f.getAccountNumber())
                .eq("ETATCHQ", f.getStatus())
                .dateRange("DTECOMPTABLE", f.getFrom(), f.getTo());
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, ChequeRemittanceView.class);
    }

    /** Returned (unpaid) cheques: remitted cheques that carry a return date. RULE TO CONFIRM: "returned" is taken to mean DATERETOURCHQ IS NOT NULL. */
    public Page<ChequeRemittanceView> searchReturned(ReturnedChequeFilter filter, Pageable pageable) {
        ReturnedChequeFilter f = filter == null ? new ReturnedChequeFilter() : filter;
        SqlFilter where = SqlFilter.create()
                .fixed("DATERETOURCHQ IS NOT NULL")
                .eq("CODAGE", f.getBranchCode())
                .eq("NUMCPTE", f.getAccountNumber())
                .eq("CODMOTIF", f.getReasonCode())
                .dateRange("DATERETOURCHQ", f.getFrom(), f.getTo());
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, ChequeRemittanceView.class);
    }

    /** Cheques of one remittance slip. */
    public List<ChequeRemittanceView> findByBordereau(String numbordereau, String codage) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("NUMBORDEREAU", numbordereau)
                .eqRequired("CODAGE", codage);
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, "NUMCHQ", ChequeRemittanceView.class);
    }
}
