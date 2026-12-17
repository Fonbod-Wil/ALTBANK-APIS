package org.altbankapi.k48.guarantee.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the guarantee module. Main source: TBLCAUTION. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CautionDto {

    /** TBLCAUTION.NUMCAUTION */
    private String cautionNumber;

    /** TBLCAUTION.CODAGE */
    private String branchCode;

    /** TBLCAUTION.NUMDOSSIER */
    private String fileNumber;

    /** TBLCAUTION.REFTYPECAUTION */
    private String typeReference;

    /** TBLCAUTION.ETAT */
    private String status;

    /** TBLCAUTION.OBJCAUTION */
    private String purpose;

    /** TBLCAUTION.BENCAUTION */
    private String beneficiary;

    /** TBLCAUTION.CODCLT */
    private String customerCode;

    /** TBLCAUTION.NOMCLIENT */
    private String customerName;

    /** TBLCAUTION.CODDEV */
    private String currencyCode;

    /** TBLCAUTION.MONTCAUTION */
    private BigDecimal amount;

    /** TBLCAUTION.ENGARESTCAUTION */
    private BigDecimal remainingCommitment;

    /** TBLCAUTION.TAUXCOMCAUTION */
    private BigDecimal commissionRate;

    /** TBLCAUTION.COMCAUTION */
    private BigDecimal commission;

    /** TBLCAUTION.TAXECAUTION */
    private BigDecimal tax;

    /** TBLCAUTION.NUMCPTE */
    private String accountNumber;

    /** TBLCAUTION.DTECAUTION */
    private LocalDateTime issueDate;

    /** TBLCAUTION.DTEECHCAUTION */
    private LocalDateTime maturityDate;

    /** TBLCAUTION.DTEANNCAUTION */
    private LocalDateTime cancellationDate;
}
