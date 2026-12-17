package org.altbankapi.k48.comex.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.VUE_CHAMP_MSG_SWIFT (view, 19 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SwiftMessageFieldView {

    /** VUE_CHAMP_MSG_SWIFT.CODETYPEMSG */
    private String codetypemsg;

    /** VUE_CHAMP_MSG_SWIFT.NUMCHAMP */
    private BigDecimal numchamp;

    /** VUE_CHAMP_MSG_SWIFT.LIBCHAMP */
    private String libchamp;

    /** VUE_CHAMP_MSG_SWIFT.OPTIONNEL */
    private String optionnel;

    /** VUE_CHAMP_MSG_SWIFT.IDSEQUENCE */
    private BigDecimal idsequence;

    /** VUE_CHAMP_MSG_SWIFT.IDBALISE */
    private BigDecimal idbalise;

    /** VUE_CHAMP_MSG_SWIFT.NUMBALISE */
    private String numbalise;

    /** VUE_CHAMP_MSG_SWIFT.ETIQUETTE */
    private String etiquette;

    /** VUE_CHAMP_MSG_SWIFT.FORMAT */
    private String format;

    /** VUE_CHAMP_MSG_SWIFT.DESCRIPBALISE */
    private String descripbalise;

    /** VUE_CHAMP_MSG_SWIFT.IDOPTION */
    private BigDecimal idoption;

    /** VUE_CHAMP_MSG_SWIFT.CODEOPTION */
    private String codeoption;

    /** VUE_CHAMP_MSG_SWIFT.FORMATOPTION */
    private String formatoption;

    /** VUE_CHAMP_MSG_SWIFT.DESCRIPOPTION */
    private String descripoption;

    /** VUE_CHAMP_MSG_SWIFT.CODAGE */
    private String codage;

    /** VUE_CHAMP_MSG_SWIFT.CODUTI */
    private String coduti;

    /** VUE_CHAMP_MSG_SWIFT.DTECREA */
    private LocalDateTime dtecrea;

    /** VUE_CHAMP_MSG_SWIFT.DTEMOD */
    private LocalDateTime dtemod;

    /** VUE_CHAMP_MSG_SWIFT.CODUTIMOD */
    private String codutimod;
}
