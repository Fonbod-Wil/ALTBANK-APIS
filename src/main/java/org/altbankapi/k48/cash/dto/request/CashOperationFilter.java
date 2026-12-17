package org.altbankapi.k48.cash.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.*;

/** Query parameters / command for the cash module. Columns from OPERATIONS_CAISSES. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CashOperationFilter {

    /** OPERATIONS_CAISSES.CODAGE */
    private String branchCode;

    /** OPERATIONS_CAISSES.CODCAIS */
    private String cashDeskCode;

    /** OPERATIONS_CAISSES.CODTYPEOPE */
    private String operationTypeCode;

    /** OPERATIONS_CAISSES.NUMCPTE */
    private String accountNumber;

    /** OPERATIONS_CAISSES.ETATOPE */
    private String status;

    @NotNull
    private LocalDate from;

    @NotNull
    private LocalDate to;
}
