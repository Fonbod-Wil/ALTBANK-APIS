package org.altbankapi.k48.compensation.dto.request;

import java.time.LocalDate;
import lombok.*;

/** Query parameters / command for the compensation module. Columns from VUE_COMPENSATION. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompensationSessionFilter {

    /** VUE_COMPENSATION.CODAGE */
    private String branchCode;

    /** VUE_COMPENSATION.CODDEV */
    private String currencyCode;

    /** VUE_COMPENSATION.TYPECOMPENS */
    private String clearingType;

    /** VUE_COMPENSATION.ETATCOMP */
    private String status;

    private LocalDate from;

    private LocalDate to;
}
