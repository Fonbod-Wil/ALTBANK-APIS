package org.altbankapi.k48.termdeposit.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the termdeposit module. Main source: DAT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TermDepositDto {

    /** DAT.NUMDAT */
    private String depositNumber;

    /** DAT.CODAGE */
    private String branchCode;

    /** DAT.CODDEV */
    private String currencyCode;

    /** DAT.CODCLIENT */
    private String customerCode;

    /** DAT.CODTDAT */
    private String typeCode;

    /** DAT.MONTANT */
    private BigDecimal amount;

    /** DAT.TAUX_INTERET */
    private BigDecimal interestRate;

    /** DAT.ETATDAT */
    private String status;

    /** DAT.SITUATIONDAT */
    private String situation;

    /** DAT.DTEEXECDAT */
    private LocalDateTime executionDate;

    /** DAT.DTEEFFETDAT */
    private LocalDateTime effectiveDate;

    /** DAT.DTEECHDAT */
    private LocalDateTime maturityDate;

    /** DAT.PERIODEVERINTDAT */
    private String interestPeriodicity;

    /** DAT.CUMULINTVERDAT */
    private BigDecimal interestPaidToDate;

    /** DAT.CUMULTAXEPERDAT */
    private BigDecimal taxToDate;

    /** DAT.CPTE_DEBITER */
    private String debitAccount;

    /** DAT.CPTE_DAT */
    private String depositAccount;

    /** DAT.CPTE_INTERET */
    private String interestAccount;

    /** DAT.NANTIDAT */
    private String pledged;
}
