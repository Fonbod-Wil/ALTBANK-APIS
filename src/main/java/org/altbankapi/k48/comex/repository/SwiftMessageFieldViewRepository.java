package org.altbankapi.k48.comex.repository;


import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.comex.entity.view.SwiftMessageFieldView;
import org.altbankapi.k48.common.dto.repository.jdbc.JdbcPaging;
import org.altbankapi.k48.common.dto.repository.jdbc.SqlFilter;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JdbcClient repository for {@link SwiftMessageFieldView}: SWIFT message field definitions (VUE_CHAMP_MSG_SWIFT).
 *
 * <ul>
 *   <li>Source: ALTBANK.VUE_CHAMP_MSG_SWIFT (database view); the row class is a plain POJO, not a JPA entity</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: SwiftMessageDto (message layout)</li>
 * </ul>
 */
@Repository
@RequiredArgsConstructor
public class SwiftMessageFieldViewRepository {

    private static final String FROM = "VUE_CHAMP_MSG_SWIFT";

    /** Explicit column list (never SELECT *): a column added to the view cannot break the mapping. */
    private static final String COLUMNS = """
            CODETYPEMSG, NUMCHAMP, LIBCHAMP, OPTIONNEL, IDSEQUENCE, IDBALISE, NUMBALISE, ETIQUETTE,
            FORMAT, DESCRIPBALISE, IDOPTION, CODEOPTION, FORMATOPTION, DESCRIPOPTION, CODAGE,
            CODUTI, DTECREA, DTEMOD, CODUTIMOD""";

    private static final String DEFAULT_ORDER = "CODETYPEMSG, NUMCHAMP";

    private final JdbcClient jdbc;

    /** Field layout of one SWIFT message type (for example MT103), in field order. */
    public List<SwiftMessageFieldView> findByMessageType(String codetypemsg) {
        SqlFilter where = SqlFilter.create()
                .eqRequired("CODETYPEMSG", codetypemsg);
        return JdbcPaging.list(jdbc, COLUMNS, FROM, where, "NUMCHAMP", SwiftMessageFieldView.class);
    }
}
