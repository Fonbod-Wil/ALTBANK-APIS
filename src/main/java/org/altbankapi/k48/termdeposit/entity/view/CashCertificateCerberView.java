package org.altbankapi.k48.termdeposit.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTCERBER.VUE_BONCAISSE (view, 8 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CashCertificateCerberView {

    /** VUE_BONCAISSE.NUMCPTE */
    private String numcpte;

    /** VUE_BONCAISSE.INTCPTE */
    private String intcpte;

    /** VUE_BONCAISSE.REFEVENEMENT */
    private String refevenement;

    /** VUE_BONCAISSE.REFPERIODE */
    private String refperiode;

    /** VUE_BONCAISSE.DATEEMISBONCAISSE */
    private LocalDateTime dateemisboncaisse;

    /** VUE_BONCAISSE.DATEECHBC */
    private LocalDateTime dateechbc;

    /** VUE_BONCAISSE.MONTANTBON */
    private BigDecimal montantbon;

    /** VUE_BONCAISSE.CODEAGENCE */
    private String codeagence;
}
