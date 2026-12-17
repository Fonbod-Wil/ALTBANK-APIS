package org.altbankapi.k48.eod.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.EDITION_FIN_JOUR (table with no primary key, 5 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EodReport {

    /** EDITION_FIN_JOUR.DTEJOUR */
    private LocalDateTime dtejour;

    /** EDITION_FIN_JOUR.CODAGE */
    private String codage;

    /** EDITION_FIN_JOUR.NUMORDRE */
    private BigDecimal numordre;

    /** EDITION_FIN_JOUR.LIBETAT */
    private String libetat;

    /** EDITION_FIN_JOUR.NOMFICHIER */
    private String nomfichier;
}
