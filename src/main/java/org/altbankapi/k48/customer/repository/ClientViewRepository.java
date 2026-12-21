package org.altbankapi.k48.customer.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.altbankapi.k48.customer.dto.request.CustomerFilter;
import org.altbankapi.k48.customer.entity.view.ClientView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;

/**
 * JdbcClient repository for {@link ClientView}: customer master joined with person / legal entity (VUE_CLIENT).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_CLIENT (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CustomerDto, CustomerSummaryDto</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class ClientViewRepository {

    private static final String FROM = "VUE_CLIENT";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            CODMUT, NOMPRENOM, ADRESSECLT, CODCAT, CODEPOSTALCLT, CODGEST, CODACT, CODPAYS,
            CODPROFILCLT, CONTACTCLT, DTEADHESION, DTEINTCHR, E_MAILCLT, FAXCLT, INTERDITCHRCLT,
            NOMCLT, NUMCASIERCCLT, NUMCONTRCLT, NUMORDRE, PHONE1CLT, PHONE2CLT, PRENOMCLT,
            REFBANMUT, REFNATCLIENT, REFNATIONBC, REFVILLE, TAXEMUT, TELEXCLT, CODPAYSNAT,
            IBU_CLIENT, DTENAIS, DTECREATION, ISSUING_AUTORITY_ID, TYPEMUT, ID_CONTREPARTY, STATUT,
            DTECREA, CODAGE, CODUTI, CODUTIMOD, DTEMOD, MVTSUBIT, CODPROF, CODREGMAT, CODPAYS_ORG,
            DEPTNAISPER, COMMNAISPER, PREDTENAISPER, PRENOMPER, NOMPER, CODTRANREV,
            SITUATIONFAMPER, REFQLITE, CODPID, NUMPIECECLT, CODQLITE, INTITULEQLITE, DTEDELIVPCLT,
            LIEUDELIVPCLT, DTEVALPIECECLT, NOMPERE, PRENOMPERE, NOMNAISMERE, PRMMRE, CODPAYSNAIS,
            NUMSECSOC, STUELLE, STATUTCLT, SITBANCAIRE, DTEDEBIB, DTEFINIB, CODPAYSEMIPID,
            RESIDENT, DEPENSEMENS, PROPRITAIRE, CODFORJUR, NUMPATENTE, NUMREGCOM, DTEETAB_RCCM,
            LIEUDEL_RCCM, AUTORITE_RCCM, INDUSTRIE, INDUSTRIE_FINANCIERE, CODTAILLE""";

    private static final String DEFAULT_ORDER = "CODMUT";

    /** API sort property to column; anything else is rejected. */
    private static final Map<String, String> SORTABLE = Map.ofEntries(
            Map.entry("codmut", "CODMUT"),
            Map.entry("nomprenom", "NOMPRENOM"),
            Map.entry("nomclt", "NOMCLT"),
            Map.entry("dteadhesion", "DTEADHESION"),
            Map.entry("statut", "STATUT"),
            Map.entry("codage", "CODAGE"),
            Map.entry("typemut", "TYPEMUT"));

    private final JdbcClient jdbc;

    /** Filtered, paged customer list. The name matches NOMPRENOM, NOMCLT or PRENOMCLT; the phone matches PHONE1CLT or PHONE2CLT. */
    public Page<ClientView> search(CustomerFilter filter, Pageable pageable) {
        CustomerFilter f = filter == null ? new CustomerFilter() : filter;
        SqlFilter where = SqlFilter.create()
                .containsIgnoreCase(f.getName(), "NOMPRENOM", "NOMCLT", "PRENOMCLT")
                .eq("TYPEMUT", f.getCustomerType())
                .eq("STATUT", f.getStatus())
                .eq("CODAGE", f.getBranchCode())
                .eq("CODGEST", f.getManagerCode())
                .eqAny(f.getPhone(), "PHONE1CLT", "PHONE2CLT");
        return JdbcPaging.page(jdbc, COLUMNS, FROM, where, SORTABLE, DEFAULT_ORDER, pageable, ClientView.class);
    }

    /** One customer by customer code. */
    public Optional<ClientView> findByCodmut(String codmut) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("CODMUT", codmut);
        return jdbc.sql("SELECT " + COLUMNS + " FROM " + FROM + where.whereClause())
                .params(where.params()).query(ClientView.class).optional();
    }
}
