package org.altbankapi.k48.account.entity.id;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.HISTORIQUE: (DTEECRITURE, CODOPE, CODAGE, NUMORDRE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LedgerEntryId implements Serializable {
    private LocalDateTime dteecriture;
    private String codope;
    private String codage;
    private BigDecimal numordre;
}
