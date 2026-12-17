package org.altbankapi.k48.compensation.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the compensation module. Main source: CPENS_CHEQUEDETAIL. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompensationItemDto {

    /** CPENS_CHEQUEDETAIL.IDCHQDETAIL */
    private BigDecimal detailId;

    /** CPENS_CHEQUEDETAIL.IDCHQGLOBAL */
    private BigDecimal batchId;

    /** CPENS_CHEQUEDETAIL.SENS */
    private BigDecimal direction;

    /** CPENS_CHEQUEDETAIL.CODAGE */
    private String branchCode;

    /** CPENS_CHEQUEDETAIL.NUMEROCHEQUE */
    private BigDecimal chequeNumber;

    /** CPENS_CHEQUEDETAIL.MONTANT */
    private BigDecimal amount;

    /** CPENS_CHEQUEDETAIL.CODEDEVISE */
    private String currencyCode;

    /** CPENS_CHEQUEDETAIL.NATURE */
    private BigDecimal natureCode;

    /** CPENS_CHEQUEDETAIL.RIBTIREUR */
    private String drawerRib;

    /** CPENS_CHEQUEDETAIL.NOMRAISONSOCTIREUR */
    private String drawerName;

    /** CPENS_CHEQUEDETAIL.RIBBENEFICIAIRE */
    private String beneficiaryRib;

    /** CPENS_CHEQUEDETAIL.NOMRAISONSOCBENEF */
    private String beneficiaryName;

    /** CPENS_CHEQUEDETAIL.DATEPRESENTATION */
    private LocalDateTime presentationDate;

    /** CPENS_CHEQUEDETAIL.DATEEMISSION */
    private LocalDateTime issueDate;

    /** CPENS_CHEQUEDETAIL.DATEREGLEMENT */
    private LocalDateTime settlementDate;

    /** CPENS_CHEQUEDETAIL.MOTIFREJET */
    private String rejectionReason;

    /** CPENS_CHEQUEDETAIL.ETATLGN */
    private String status;
}
