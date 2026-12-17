package org.altbankapi.k48.eod.entity.id;

import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.HIST_JOURNAL_INTERET: (NUMCPTE, CODAGE, CODDEV, REF_PERIODE, CODOPE, DTECOMPTABLE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InterestJournalHistoryId implements Serializable {
    private String numcpte;
    private String codage;
    private String coddev;
    private String refPeriode;
    private String codope;
    private LocalDateTime dtecomptable;
}
