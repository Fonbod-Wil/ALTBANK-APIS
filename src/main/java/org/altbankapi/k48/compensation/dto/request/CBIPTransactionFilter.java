package org.altbankapi.k48.compensation.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.*;

/** Query parameters / command for the compensation module. Columns from HISTO_CBIP_DETAIL. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CBIPTransactionFilter {

    /** HISTO_CBIP_DETAIL.NUMERO_IMPORT */
    private BigDecimal importNumber;

    /** HISTO_CBIP_DETAIL.NUMERO_COMPTE */
    private String accountNumber;

    /** HISTO_CBIP_DETAIL.STATUT */
    private String status;

    private LocalDate from;

    private LocalDate to;
}
