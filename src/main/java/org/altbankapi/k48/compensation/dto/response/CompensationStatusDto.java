package org.altbankapi.k48.compensation.dto.response;

import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the compensation module. Main source: COMPENSATION. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompensationStatusDto {

    /** COMPENSATION.CODAGE */
    private String branchCode;

    /** COMPENSATION.DTECOMPENSE */
    private LocalDateTime clearingDate;

    /** COMPENSATION.CODDEV */
    private String currencyCode;

    /** COMPENSATION.TYPECOMPENS */
    private String clearingType;

    /** COMPENSATION.ETATCOMP */
    private String status;

    /** COMPENSATION.DTEMOD */
    private LocalDateTime lastModified;
}
