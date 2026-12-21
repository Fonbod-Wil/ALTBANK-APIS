package org.altbankapi.k48.transfer.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.transfer.dto.request.CompensableTransferFilter;
import org.altbankapi.k48.transfer.entity.view.CompensableTransferView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Map;

/**
 * JdbcClient repository for {@link CompensableTransferView}: transfers eligible for clearing (VUE_VIRCOMPENSABLE).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_VIRCOMPENSABLE (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CompensableTransferDto</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class CompensableTransferViewRepository {

    private static final String FROM = "VUE_VIRCOMPENSABLE";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            REFVIR, CODDEV, MONTVIR, CODAGE, DTECOMPTABLE, CODDEST, DTECOMPENS, NUMCPTE_DB,
            CODDEV_DB, MONTVIR_DEVDEB, MNT_DEBIT, TYPEVIR, DONNEUR_ORDRE, CODBNK, CODGUICHET,
            CODAGEDEST, NUMCPTE_CR, CODDEV_CD, MONTVIR_DEVCRED, MNT_CREDIT, NOM_BENEFICIAIRE,
            NUMCPTE_BENEF, NATVIR, CODTYPEOPE, CODOPE, ETATOPE, NATVIRBC, ADRESSE_ORD,
            ADRESSE_BENEF, MOTIF, TYPECOMPENS, REFECHVIR, REFDETAILVIR, CODCLIENTOD, CODCLIENTBEN,
            FRAISBENFVIR, PRESENTER, DTEPRESENTATION, CODMOTIF_TELCOMPENS, ENVOI_TELCOMPENS,
            CODCCOMPENS, CODPAYSDEST, MOTIFREPRESENT, CODAGETRANS, REF_OPEBANK, REFOPE_FCD,
            NUMERO_BL, NOM_DECLARANT""";

    private static final String DEFAULT_ORDER = "REFVIR, CODAGE";

    /** API sort property to column; anything else is rejected. */
    private static final Map<String, String> SORTABLE = Map.ofEntries(
            Map.entry("refvir", "REFVIR"),
            Map.entry("dtecomptable", "DTECOMPTABLE"),
            Map.entry("montvir", "MONTVIR"),
            Map.entry("dtecompens", "DTECOMPENS"));

    private final JdbcClient jdbc;

    /** Filtered, paged list of compensable transfers. */
    public Page<CompensableTransferView> search(CompensableTransferFilter filter, Pageable pageable) {
        CompensableTransferFilter f = filter == null ? new CompensableTransferFilter() : filter;
        SqlFilter where = SqlFilter.create()
                .eq("CODAGE", f.getBranchCode())
                .eq("CODTYPEOPE", f.getOperationTypeCode())
                .dateRange("DTECOMPTABLE", f.getFrom(), f.getTo());
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, CompensableTransferView.class);
    }
}
