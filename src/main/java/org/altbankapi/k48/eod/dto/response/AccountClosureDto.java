package org.altbankapi.k48.eod.dto.response;

import java.math.BigDecimal;
import lombok.*;

/** Response DTO for the eod module. Main source: COND_ARRETE_COMPTE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountClosureDto {

    /** COND_ARRETE_COMPTE.CODAGE */
    private String branchCode;

    /** COND_ARRETE_COMPTE.NUMCPTE */
    private String accountNumber;

    /** COND_ARRETE_COMPTE.CODDEV */
    private String currencyCode;

    /** COND_ARRETE_COMPTE.REFCONDARRETE */
    private String conditionReference;

    /** COND_ARRETE.LIBCOND_ARRETE */
    private String conditionLabel;

    /** COND_ARRETE.PERIODARRETE */
    private String periodicity;

    /** COND_ARRETE.TAUX_INT_DEB */
    private BigDecimal debitInterestRate;

    /** COND_ARRETE.TAUX_INT_CRED */
    private BigDecimal creditInterestRate;

    /** COND_ARRETE.FRAIS_FIXES */
    private BigDecimal fixedFees;
}
