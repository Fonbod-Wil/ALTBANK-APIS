package org.altbankapi.k48.transfer.dto.request;

import java.time.LocalDate;
import lombok.*;

/** Query parameters / command for the transfer module. Columns from VIREMENT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransferFilter {

    /** VIREMENT.CODAGE */
    private String branchCode;

    /** VIREMENT.CODDEV */
    private String currencyCode;

    /** VIREMENT.ETATVIR */
    private String status;

    /** VIREMENT.CODTYPEOPE */
    private String operationTypeCode;

    /** VIREMENT.CODCLIENTOD */
    private String customerCode;

    /** VIREMENT.CPTEADEBITER */
    private String debitAccount;

    private LocalDate from;

    private LocalDate to;
}
