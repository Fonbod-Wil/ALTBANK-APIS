package org.altbankapi.k48.transfer.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the transfer module. Main source: VUE_VIRCOMPENSABLE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompensableTransferDto {

    /** VUE_VIRCOMPENSABLE.REFVIR */
    private String reference;

    /** VUE_VIRCOMPENSABLE.CODAGE */
    private String branchCode;

    /** VUE_VIRCOMPENSABLE.CODDEV */
    private String currencyCode;

    /** VUE_VIRCOMPENSABLE.MONTVIR */
    private BigDecimal amount;

    /** VUE_VIRCOMPENSABLE.DTECOMPTABLE */
    private LocalDateTime accountingDate;

    /** VUE_VIRCOMPENSABLE.DTECOMPENS */
    private LocalDateTime clearingDate;

    /** VUE_VIRCOMPENSABLE.CODTYPEOPE */
    private String operationTypeCode;

    /** VUE_VIRCOMPENSABLE.CODOPE */
    private String operationCode;

    /** VUE_VIRCOMPENSABLE.ETATOPE */
    private String status;

    /** VUE_VIRCOMPENSABLE.NUMCPTE_DB */
    private String debitAccount;

    /** VUE_VIRCOMPENSABLE.NUMCPTE_CR */
    private String creditAccount;

    /** VUE_VIRCOMPENSABLE.DONNEUR_ORDRE */
    private String originator;

    /** VUE_VIRCOMPENSABLE.NOM_BENEFICIAIRE */
    private String beneficiaryName;

    /** VUE_VIRCOMPENSABLE.NUMCPTE_BENEF */
    private String beneficiaryAccount;

    /** VUE_VIRCOMPENSABLE.CODBNK */
    private String bankCode;

    /** VUE_VIRCOMPENSABLE.CODGUICHET */
    private String counterCode;

    /** VUE_VIRCOMPENSABLE.MOTIF */
    private String reason;

    /** VUE_VIRCOMPENSABLE.TYPECOMPENS */
    private String clearingType;
}
