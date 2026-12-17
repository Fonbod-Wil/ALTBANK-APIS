package org.altbankapi.k48.cheque.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.CHEQUEPRESENTER (view, 10 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PresentedChequeView {

    /** CHEQUEPRESENTER.CODAGE */
    private String codage;

    /** CHEQUEPRESENTER.CODDEV */
    private String coddev;

    /** CHEQUEPRESENTER.CODBNK */
    private String codbnk;

    /** CHEQUEPRESENTER.CODGUICHET */
    private String codguichet;

    /** CHEQUEPRESENTER.DTECOMPENSATION */
    private LocalDateTime dtecompensation;

    /** CHEQUEPRESENTER.SORTCHQ */
    private String sortchq;

    /** CHEQUEPRESENTER.TYPECOMPENS */
    private String typecompens;

    /** CHEQUEPRESENTER.ENVOI_TELCOMPENS */
    private String envoiTelcompens;

    /** CHEQUEPRESENTER.NOMBRE */
    private BigDecimal nombre;

    /** CHEQUEPRESENTER.MONTTOTAL */
    private BigDecimal monttotal;
}
