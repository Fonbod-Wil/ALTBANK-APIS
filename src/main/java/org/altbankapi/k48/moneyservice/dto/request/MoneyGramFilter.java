package org.altbankapi.k48.moneyservice.dto.request;

import java.time.LocalDate;
import lombok.*;

/** Query parameters / command for the moneyservice module. Columns from OPERATION_MONEYGRAM. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MoneyGramFilter {

    /** OPERATION_MONEYGRAM.CODAGE */
    private String branchCode;

    /** OPERATION_MONEYGRAM.ETATOPE */
    private String status;

    private LocalDate from;

    private LocalDate to;
}
