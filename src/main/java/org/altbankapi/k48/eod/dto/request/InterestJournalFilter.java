package org.altbankapi.k48.eod.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.*;

/** Query parameters / command for the eod module. Columns from JOURNAL_INTERET. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterestJournalFilter {

    /** JOURNAL_INTERET.CODAGE */
    private String branchCode;

    /** JOURNAL_INTERET.NUMCPTE */
    private String accountNumber;

    /** JOURNAL_INTERET.CODDEV */
    private String currencyCode;

    @NotNull
    private LocalDate from;

    @NotNull
    private LocalDate to;
}
