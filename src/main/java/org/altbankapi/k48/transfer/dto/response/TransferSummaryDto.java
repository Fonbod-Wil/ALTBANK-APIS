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
public class TransferSummaryDto {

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

    /** VIREMENT.CODTYPEOPE */
    private String operationTypeCode;

    /** VIREMENT.ETATVIR */
    private String status;

    /** VIREMENT.DTECOMP */
    private LocalDateTime accountingDate;

    /** VIREMENT.DONNEUR_ORDRE */
    private String originator;

    /** VIREMENT.BENEFICIAIRE */
    private String beneficiary;
}
