package org.altbankapi.k48.account.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.*;

/** Response DTO for the account module. Main source: COMPTES. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BalanceDto {

    /** COMPTES.CODAGE */
    private String branchCode;

    /** COMPTES.NUMCPTE */
    private String accountNumber;

    /** COMPTES.CODDEV */
    private String currencyCode;

    /** COMPTES.SOLDE_COMPTABLE */
    private BigDecimal accountingBalance;

    /** COMPTES.SOLDE_JOURNALIER */
    private BigDecimal dailyBalance;

    /** COMPTES.MONT_DECOUVERT */
    private BigDecimal overdraftLimit;

    /** COMPTES.MONTANT_RESERVE */
    private BigDecimal reservedAmount;

    /** from the rewritten getAcctBalance query */
    private BigDecimal minimumBalance;

    /** daily + overdraft - reserve - minimum */
    private BigDecimal availableBalance;

    /** SUM(MONTANT_CREDIT_-_MONTANT_DEBIT)_up_to_asOfDate */
    private BigDecimal historicalBalance;

    /** date the balance applies to */
    private LocalDate asOfDate;
}
