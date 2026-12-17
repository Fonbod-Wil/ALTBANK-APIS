package org.altbankapi.k48.transfer.dto.request;

import java.time.LocalDate;
import lombok.*;

/** Query parameters / command for the transfer module. Columns from VUE_VIRCOMPENSABLE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompensableTransferFilter {

    /** VUE_VIRCOMPENSABLE.CODAGE */
    private String branchCode;

    /** VUE_VIRCOMPENSABLE.CODTYPEOPE */
    private String operationTypeCode;

    private LocalDate from;

    private LocalDate to;
}
