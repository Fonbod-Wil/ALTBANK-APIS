package org.altbankapi.k48.moneyservice.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the moneyservice module. Main source: OPERATION_MONEYGRAM. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MoneyGramTxDto {

    /** OPERATION_MONEYGRAM.REFOPEMNG */
    private String reference;

    /** OPERATION_MONEYGRAM.CODAGE */
    private String branchCode;

    /** OPERATION_MONEYGRAM.TYPE_OPE */
    private String operationType;

    /** OPERATION_MONEYGRAM.CODTYPEOPE */
    private String operationTypeCode;

    /** OPERATION_MONEYGRAM.CODOPE */
    private String operationCode;

    /** OPERATION_MONEYGRAM.ETATOPE */
    private String status;

    /** OPERATION_MONEYGRAM.MNGNOM */
    private String customerName;

    /** OPERATION_MONEYGRAM.NUMCPTE */
    private String accountNumber;

    /** OPERATION_MONEYGRAM.CODCAIS */
    private String cashDeskCode;

    /** OPERATION_MONEYGRAM.CODDEV */
    private String currencyCode;

    /** OPERATION_MONEYGRAM.MONTANT */
    private BigDecimal amount;

    /** OPERATION_MONEYGRAM.MONTDEVNAT */
    private BigDecimal amountLocal;

    /** OPERATION_MONEYGRAM.TOTAL_COM */
    private BigDecimal commission;

    /** OPERATION_MONEYGRAM.TOTAL_TAXE */
    private BigDecimal tax;

    /** OPERATION_MONEYGRAM.MONT_A_REMETTRE */
    private BigDecimal amountToRemit;

    /** OPERATION_MONEYGRAM.MONT_EFF_REMIS */
    private BigDecimal amountRemitted;

    /** OPERATION_MONEYGRAM.CODPAYS */
    private String countryCode;

    /** OPERATION_MONEYGRAM.DTE_COMPTABLE */
    private LocalDateTime accountingDate;

    /** OPERATION_MONEYGRAM.MOTIF */
    private String reason;
}
