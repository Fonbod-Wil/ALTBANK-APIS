package org.altbankapi.k48.transfer.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the transfer module. Main source: VIREMENT_PERMANENT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StandingOrderDto {

    /** VIREMENT_PERMANENT.REFVIR */
    private String reference;

    /** VIREMENT_PERMANENT.CODAGE */
    private String branchCode;

    /** VIREMENT_PERMANENT.PERIODICITE_VIREMENT */
    private String periodicity;

    /** VIREMENT_PERMANENT.ETAT_VIREMENT */
    private String status;

    /** VIREMENT_PERMANENT.NOMBRE_ECHEANCE */
    private BigDecimal numberOfInstallments;

    /** VIREMENT_PERMANENT.DTEPREECHVIR */
    private LocalDateTime firstDueDate;

    /** VIREMENT_PERMANENT.DTEECH */
    private LocalDateTime nextDueDate;

    /** VIREMENT_PERMANENT.DTE_DER_EXEC */
    private LocalDateTime lastExecutionDate;

    /** VIREMENT_PERMANENT.DTEDEBSUSPVIRPERM */
    private LocalDateTime suspensionStart;

    /** VIREMENT_PERMANENT.DTEFINSUSPVIRPERM */
    private LocalDateTime suspensionEnd;

    /** VIREMENT_PERMANENT.DATE_ARRET */
    private LocalDateTime stopDate;

    /** VIREMENT.MONTVIR */
    private BigDecimal amount;

    /** VIREMENT.CODDEV */
    private String currencyCode;

    /** VIREMENT.BENEFICIAIRE */
    private String beneficiary;
}
