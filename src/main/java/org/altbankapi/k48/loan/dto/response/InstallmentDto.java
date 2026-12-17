package org.altbankapi.k48.loan.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the loan module. Main source: ECHEANCE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InstallmentDto {

    /** ECHEANCE.CODECH */
    private BigDecimal installmentId;

    /** ECHEANCE.CODAGE */
    private String branchCode;

    /** ECHEANCE.REFAVE */
    private BigDecimal amendmentReference;

    /** ECHEANCE.NUMORDRE */
    private BigDecimal number;

    /** ECHEANCE.DTEECH */
    private LocalDateTime dueDate;

    /** ECHEANCE.ETATECH */
    private String status;

    /** ECHEANCE.MONTECH */
    private BigDecimal installmentAmount;

    /** ECHEANCE.AMORTECH */
    private BigDecimal principal;

    /** ECHEANCE.MONTINTECH */
    private BigDecimal interest;

    /** ECHEANCE.MONTTAXEECH */
    private BigDecimal tax;

    /** ECHEANCE.MONTINTTTCECH */
    private BigDecimal interestInclTax;

    /** ECHEANCE.MONTCAPRESTECH */
    private BigDecimal remainingPrincipal;

    /** ECHEANCE.AMORTPAYE */
    private BigDecimal principalPaid;

    /** ECHEANCE.INTPAYE */
    private BigDecimal interestPaid;

    /** ECHEANCE.TAXEPAYE */
    private BigDecimal taxPaid;

    /** ECHEANCE.MONTINTRETECH */
    private BigDecimal lateInterest;

    /** ECHEANCE.DTEPAIEECH */
    private LocalDateTime paymentDate;

    /** ECHEANCE.DTEIMPECH */
    private LocalDateTime unpaidSince;
}
