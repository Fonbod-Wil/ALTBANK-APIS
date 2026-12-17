package org.altbankapi.k48.transfer.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the transfer module. Main source: VIREMENT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransferDto {

    /** VIREMENT.REFVIR */
    private String reference;

    /** VIREMENT.CODAGE */
    private String branchCode;

    /** VIREMENT.CODDEV */
    private String currencyCode;

    /** VIREMENT.MONTVIR */
    private BigDecimal amount;

    /** VIREMENT.TYPEVIR */
    private String transferType;

    /** VIREMENT.NATVIR */
    private String nature;

    /** VIREMENT.CODTYPEOPE */
    private String operationTypeCode;

    /** VIREMENT.CODOPE */
    private String operationCode;

    /** VIREMENT.ETATVIR */
    private String status;

    /** VIREMENT.MOTIF */
    private String reason;

    /** VIREMENT.DTECOMP */
    private LocalDateTime accountingDate;

    /** VIREMENT.CPTEADEBITER */
    private String debitAccount;

    /** VIREMENT.CODDEV_CPTEDB */
    private String debitCurrencyCode;

    /** VIREMENT.MONTANTVIR_DEBIT */
    private BigDecimal debitAmount;

    /** VIREMENT.DTEVALDB */
    private LocalDateTime debitValueDate;

    /** VIREMENT.CPTEACREDITER */
    private String creditAccount;

    /** VIREMENT.CODDEV_CPTCR */
    private String creditCurrencyCode;

    /** VIREMENT.MONTVIRCREDIT */
    private BigDecimal creditAmount;

    /** VIREMENT.DTEVALCR */
    private LocalDateTime creditValueDate;

    /** VIREMENT.DONNEUR_ORDRE */
    private String originator;

    /** VIREMENT.CODCLIENTOD */
    private String originatorCustomerCode;

    /** VIREMENT.ADRESSE_ORD */
    private String originatorAddress;

    /** VIREMENT.BENEFICIAIRE */
    private String beneficiary;

    /** VIREMENT.CODCLIENTBEN */
    private String beneficiaryCustomerCode;

    /** VIREMENT.COMPTE_BENEF */
    private String beneficiaryAccount;

    /** VIREMENT.ADRBENEFVIR */
    private String beneficiaryAddress;

    /** VIREMENT.CODAGEDEST */
    private String destinationBranchCode;

    /** VIREMENT.CODBNK */
    private String bankCode;

    /** VIREMENT.CODGUICHET */
    private String counterCode;

    /** VIREMENT.COMMISSION */
    private BigDecimal commission;

    /** VIREMENT.TAXE */
    private BigDecimal tax;

    /** VIREMENT.TAUX_CHANGE */
    private BigDecimal exchangeRate;

    /** VIREMENT.TYPECOMPENS */
    private String clearingType;
}
