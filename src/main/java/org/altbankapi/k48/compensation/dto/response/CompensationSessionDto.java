package org.altbankapi.k48.compensation.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the compensation module. Main source: VUE_COMPENSATION. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompensationSessionDto {

    /** VUE_COMPENSATION.DTECOMPENSE */
    private LocalDateTime clearingDate;

    /** VUE_COMPENSATION.CODAGE */
    private String branchCode;

    /** VUE_COMPENSATION.CODDEV */
    private String currencyCode;

    /** VUE_COMPENSATION.CODISODEV */
    private String currencyIso;

    /** VUE_COMPENSATION.TYPECOMPENS */
    private String clearingType;

    /** VUE_COMPENSATION.ETATCOMP */
    private String status;

    /** VUE_COMPENSATION.SOLDEBC */
    private BigDecimal balance;

    /** VUE_COMPENSATION.NBRE_CHQ_PRE */
    private BigDecimal chequesPresentedCount;

    /** VUE_COMPENSATION.MONT_CHQ_PRE */
    private BigDecimal chequesPresentedAmount;

    /** VUE_COMPENSATION.NBRE_CHQ_REC */
    private BigDecimal chequesReceivedCount;

    /** VUE_COMPENSATION.MONT_CHQ_REC */
    private BigDecimal chequesReceivedAmount;

    /** VUE_COMPENSATION.NBRE_EFF_PRE */
    private BigDecimal billsPresentedCount;

    /** VUE_COMPENSATION.MONT_EFF_PRE */
    private BigDecimal billsPresentedAmount;

    /** VUE_COMPENSATION.NBRE_EFF_REC */
    private BigDecimal billsReceivedCount;

    /** VUE_COMPENSATION.MONT_EFF_REC */
    private BigDecimal billsReceivedAmount;

    /** VUE_COMPENSATION.NBRE_VIR_PRE */
    private BigDecimal transfersPresentedCount;

    /** VUE_COMPENSATION.MONT_VIREMENT_PRE */
    private BigDecimal transfersPresentedAmount;

    /** VUE_COMPENSATION.NBRE_VIR_REC */
    private BigDecimal transfersReceivedCount;

    /** VUE_COMPENSATION.MONT_VIREMENT_REC */
    private BigDecimal transfersReceivedAmount;
}
