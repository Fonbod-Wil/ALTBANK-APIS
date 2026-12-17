package org.altbankapi.k48.cash.dto.response;

import java.time.LocalDate;
import java.util.List;
import lombok.*;

/** Response DTO for the cash module. Main source: CAISSE_JOUR. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CashJournalDto {

    /** CAISSE_JOUR.CODCAIS */
    private String cashDeskCode;

    /** CAISSE_JOUR.CODAGE */
    private String branchCode;

    private LocalDate from;

    private LocalDate to;

    private List<CashierSessionDto> sessions;

    private List<CashOperationDto> operations;
}
