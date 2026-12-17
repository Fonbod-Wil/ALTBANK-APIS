package org.altbankapi.k48.eod.entity.id;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.HIST_ECRIT_ARRETE: (CODOPE, CODAGE, DTE_COMPTABLE, NUMORDRE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClosingEntryId implements Serializable {
    private String codope;
    private String codage;
    private LocalDateTime dteComptable;
    private BigDecimal numordre;
}
