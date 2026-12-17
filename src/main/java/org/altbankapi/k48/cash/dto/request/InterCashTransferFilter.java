package org.altbankapi.k48.cash.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.*;

/** Query parameters / command for the cash module. Columns from TRANS_INTERCAISSE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterCashTransferFilter {

    /** TRANS_INTERCAISSE.CODAGE */
    private String branchCode;

    /** TRANS_INTERCAISSE.ETATTRANS */
    private String status;

    @NotNull
    private LocalDate from;

    @NotNull
    private LocalDate to;
}
