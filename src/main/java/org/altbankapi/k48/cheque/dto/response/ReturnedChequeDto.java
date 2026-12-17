package org.altbankapi.k48.cheque.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the cheque module. Main source: VUE_REMISECHQ. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReturnedChequeDto {

    /** VUE_REMISECHQ.NUMBORDEREAU */
    private String slipNumber;

    /** VUE_REMISECHQ.CODAGE */
    private String branchCode;

    /** VUE_REMISECHQ.NUMCHQ */
    private String chequeNumber;

    /** VUE_REMISECHQ.CODBNK */
    private String bankCode;

    /** VUE_REMISECHQ.MONTANT */
    private BigDecimal amount;

    /** VUE_REMISECHQ.CODDEV */
    private String currencyCode;

    /** VUE_REMISECHQ.NUMCPTE */
    private String accountNumber;

    /** VUE_REMISECHQ.EMETTEUR */
    private String issuer;

    /** VUE_REMISECHQ.BENEFICIAIRE */
    private String beneficiary;

    /** VUE_REMISECHQ.CODMOTIF */
    private String reasonCode;

    /** VUE_REMISECHQ.DATERETOURCHQ */
    private LocalDateTime returnDate;

    /** VUE_REMISECHQ.ETATCHQ */
    private String status;

    /** VUE_REMISECHQ.SORTCHQ */
    private String outcome;
}
