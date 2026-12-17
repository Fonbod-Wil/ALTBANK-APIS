package org.altbankapi.k48.eod.entity.id;

import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.JOURNAL_INTERET: (NUMCPTE, CODAGE, CODDEV, CODOPE, DTECOMPTABLE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InterestJournalId implements Serializable {
    private String numcpte;
    private String codage;
    private String coddev;
    private String codope;
    private LocalDateTime dtecomptable;
}
