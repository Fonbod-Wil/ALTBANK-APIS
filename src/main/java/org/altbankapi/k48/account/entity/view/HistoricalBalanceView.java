package org.altbankapi.k48.account.entity.view;

import java.math.BigDecimal;
import lombok.*;

/**
 * Row model for ALTBANK.VSOLDEHISTO (view, 4 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HistoricalBalanceView {

    /** VSOLDEHISTO.NUMCPTE */
    private String numcpte;

    /** VSOLDEHISTO.CODDEV */
    private String coddev;

    /** VSOLDEHISTO.CODAGE */
    private String codage;

    /** VSOLDEHISTO.SOLDE_HISTO */
    private BigDecimal soldeHisto;
}
