package org.altbankapi.k48.loan.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the loan module. Main source: CREDIT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanDto {

    /** CREDIT.REFCRED */
    private String loanReference;

    /** CREDIT.CODAGE */
    private String branchCode;

    /** CREDIT.CODDEV */
    private String currencyCode;

    /** CREDIT.CODMUT */
    private String customerCode;

    /** CREDIT.ETATCREDIT */
    private String status;

    /** CREDIT.CODTYPECRED */
    private String loanTypeCode;

    /** CREDIT.MOTIF */
    private String purpose;

    /** CREDIT.MONTSOLLICITE */
    private BigDecimal requestedAmount;

    /** CREDIT.MONTACC */
    private BigDecimal approvedAmount;

    /** CREDIT.MONTANT_MISE_PLACE */
    private BigDecimal disbursedAmount;

    /** CREDIT.NBR_ECHEANCE_SOL */
    private BigDecimal requestedInstallments;

    /** CREDIT.NBRE_ECHEANCE_ACC */
    private BigDecimal approvedInstallments;

    /** CREDIT.PERIODICITE_ECH */
    private String periodicity;

    /** CREDIT.TAUX_INTERET */
    private BigDecimal interestRate;

    /** CREDIT.COMMISSION */
    private BigDecimal commission;

    /** CREDIT.MONTASSURANCE */
    private BigDecimal insuranceAmount;

    /** CREDIT.DTEACC */
    private LocalDateTime approvalDate;

    /** CREDIT.DTE_COMITE */
    private LocalDateTime committeeDate;

    /** CREDIT.DTEFIRSTECH */
    private LocalDateTime firstInstallmentDate;

    /** CREDIT.DTEDERECH */
    private LocalDateTime lastInstallmentDate;

    /** CREDIT.DTEDERDEBLO */
    private LocalDateTime lastDisbursementDate;

    /** CREDIT.CPTE_PRINCIPAL */
    private String principalAccount;

    /** CREDIT.CPTE_IMPAYE */
    private String unpaidAccount;

    /** from the rewritten residual query */
    private BigDecimal residualAmount;
}
