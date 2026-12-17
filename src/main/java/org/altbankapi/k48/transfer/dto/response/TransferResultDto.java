package org.altbankapi.k48.transfer.dto.response;

import lombok.*;

/** Response DTO for the transfer module. Main source: VIREMENT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransferResultDto {

    /** VIREMENT.REFVIR */
    private String reference;

    /** VIREMENT.CODAGE */
    private String branchCode;

    /** VIREMENT.CODTYPEOPE */
    private String operationTypeCode;

    /** VIREMENT.ETATVIR */
    private String status;

    /** false until G-01 is closed */
    private boolean balancePosted;

    private String message;
}
