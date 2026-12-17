package org.altbankapi.k48.eod.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the eod module. Main source: JOURNAL_INTERET. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterestJournalDto {

    /** JOURNAL_INTERET.NUMCPTE */
    private String accountNumber;

    /** JOURNAL_INTERET.CODAGE */
    private String branchCode;

    /** JOURNAL_INTERET.CODDEV */
    private String currencyCode;

    /** JOURNAL_INTERET.CODOPE */
    private String operationCode;

    /** JOURNAL_INTERET.DTECOMPTABLE */
    private LocalDateTime accountingDate;

    /** JOURNAL_INTERET.DTE_VALEUR */
    private LocalDateTime valueDate;

    /** JOURNAL_INTERET.INTERET_DEBITEUR */
    private BigDecimal debitInterest;

    /** JOURNAL_INTERET.INTERET_CREDITEUR */
    private BigDecimal creditInterest;

    /** JOURNAL_INTERET.FRAIS_FIXE */
    private BigDecimal fixedFees;

    /** JOURNAL_INTERET.COM_DECOUVERT */
    private BigDecimal overdraftCommission;

    /** JOURNAL_INTERET.COM_MOUVEMENT */
    private BigDecimal movementCommission;

    /** JOURNAL_INTERET.TVA */
    private BigDecimal vat;

    /** JOURNAL_INTERET.ETATECRITURE */
    private String status;
}
