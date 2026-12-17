package org.altbankapi.k48.cash.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.*;

/** Query parameters / command for the cash module. Columns from CAISSE_JOUR. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CashierSessionFilter {

    /** CAISSE_JOUR.CODAGE */
    private String branchCode;

    /** CAISSE_JOUR.CODCAIS */
    private String cashDeskCode;

    @NotNull
    private LocalDate from;

    @NotNull
    private LocalDate to;
}
