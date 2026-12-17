package org.altbankapi.k48.cheque.dto.response;

import java.math.BigDecimal;
import lombok.*;

/** Response DTO for the cheque module. Main source: TYPE_CHEQUIER. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeTypeDto {

    /** TYPE_CHEQUIER.REFTCHR */
    private String reference;

    /** TYPE_CHEQUIER.CODAGE */
    private String branchCode;

    /** TYPE_CHEQUIER.INTITULE */
    private String label;

    /** TYPE_CHEQUIER.NBRCHQCHR */
    private BigDecimal numberOfLeaves;

    /** TYPE_CHEQUIER.FRAISDEMCHR */
    private BigDecimal requestFee;

    /** TYPE_CHEQUIER.FRAISREMCHR */
    private BigDecimal deliveryFee;

    /** TYPE_CHEQUIER.CODDEV */
    private String currencyCode;
}
