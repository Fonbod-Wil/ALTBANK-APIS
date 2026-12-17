package org.altbankapi.k48.cash.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the cash module. Main source: TRANS_INTERCAISSE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterCashTransferDto {

    /** TRANS_INTERCAISSE.REF_TRANS */
    private String reference;

    /** TRANS_INTERCAISSE.CODAGE */
    private String branchCode;

    /** TRANS_INTERCAISSE.MONTANT */
    private BigDecimal amount;

    /** TRANS_INTERCAISSE.CODDEV */
    private String currencyCode;

    /** TRANS_INTERCAISSE.MODTRANS */
    private String mode;

    /** TRANS_INTERCAISSE.ETATTRANS */
    private String status;

    /** TRANS_INTERCAISSE.ETATOPE */
    private String operationStatus;

    /** TRANS_INTERCAISSE.CODCAIS_S */
    private String sourceCashDesk;

    /** TRANS_INTERCAISSE.CODCAIS_C */
    private String targetCashDesk;

    /** TRANS_INTERCAISSE.NUMCPTE_S */
    private String sourceAccount;

    /** TRANS_INTERCAISSE.NUMCPTE_C */
    private String targetAccount;

    /** TRANS_INTERCAISSE.CODAGE_O */
    private String sourceBranch;

    /** TRANS_INTERCAISSE.CODAGE_D */
    private String destinationBranch;

    /** TRANS_INTERCAISSE.DTECOMPI */
    private LocalDateTime issueDate;

    /** TRANS_INTERCAISSE.DTECOMPS */
    private LocalDateTime receiptDate;

    /** TRANS_INTERCAISSE.REFPIECE */
    private String pieceReference;
}
