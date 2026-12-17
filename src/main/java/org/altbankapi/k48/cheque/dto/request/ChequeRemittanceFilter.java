package org.altbankapi.k48.cheque.dto.request;

import java.time.LocalDate;
import lombok.*;

/** Query parameters / command for the cheque module. Columns from VUE_REMISECHQ. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeRemittanceFilter {

    /** VUE_REMISECHQ.CODAGE */
    private String branchCode;

    /** VUE_REMISECHQ.NUMCPTE */
    private String accountNumber;

    /** VUE_REMISECHQ.ETATCHQ */
    private String status;

    private LocalDate from;

    private LocalDate to;
}
