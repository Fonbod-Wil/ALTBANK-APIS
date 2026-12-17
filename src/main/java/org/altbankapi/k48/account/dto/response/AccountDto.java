package org.altbankapi.k48.account.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the account module. Main source: COMPTES. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto {

    /** COMPTES.CODAGE */
    private String branchCode;

    /** COMPTES.NUMCPTE */
    private String accountNumber;

    /** COMPTES.CODDEV */
    private String currencyCode;

    /** COMPTES.CLECPTE */
    private String ribKey;

    /** COMPTES.LIBCPTE */
    private String label;

    /** COMPTES.ETATCPTE */
    private String status;

    /** COMPTES.CODMUT */
    private String customerCode;

    /** COMPTES.CODPROD */
    private String productCode;

    /** COMPTES.CODCHAP */
    private String chapterCode;

    /** COMPTES.CODNATCPTE */
    private String accountNatureCode;

    /** COMPTES.CODGEST */
    private String managerCode;

    /** COMPTES.SOLDE_COMPTABLE */
    private BigDecimal accountingBalance;

    /** COMPTES.SOLDE_JOURNALIER */
    private BigDecimal dailyBalance;

    /** COMPTES.MONTANT_RESERVE */
    private BigDecimal reservedAmount;

    /** COMPTES.CUMUL_CREDIT */
    private BigDecimal totalCredits;

    /** COMPTES.CUMUL_DEBIT */
    private BigDecimal totalDebits;

    /** COMPTES.DECOUVERT_ACCORDE */
    private String overdraftGranted;

    /** COMPTES.MONT_DECOUVERT */
    private BigDecimal overdraftLimit;

    /** COMPTES.DTE_DEBUT_DECOUVERT */
    private LocalDateTime overdraftStartDate;

    /** COMPTES.DTE_ECH_DECOUVERT */
    private LocalDateTime overdraftEndDate;

    /** COMPTES.DTE_OUVERTURE */
    private LocalDateTime openingDate;

    /** COMPTES.DTE_FERMTURE */
    private LocalDateTime closingDate;

    /** COMPTES.MOTIF_FERMETURE */
    private String closingReason;

    /** COMPTES.DTE_DERNIER_MVT */
    private LocalDateTime lastMovementDate;

    /** COMPTES.DTE_DERNIER_CRED */
    private LocalDateTime lastCreditDate;

    /** COMPTES.DTE_DERNIER_DEB */
    private LocalDateTime lastDebitDate;

    /** COMPTES.SENS_OPPO */
    private String oppositionDirection;
}
