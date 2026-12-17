package org.altbankapi.k48.comex.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the comex module. Main source: TBLREMDOC. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentaryCollectionDto {

    /** TBLREMDOC.REFRDOC */
    private String reference;

    /** TBLREMDOC.CODAGE */
    private String branchCode;

    /** TBLREMDOC.TYPERDOC */
    private String collectionType;

    /** TBLREMDOC.ETATRDOC */
    private String status;

    /** TBLREMDOC.ETATREGRDOC */
    private String settlementStatus;

    /** TBLREMDOC.CODDEVRDOC */
    private String currencyCode;

    /** TBLREMDOC.MONTRDOC */
    private BigDecimal amount;

    /** TBLREMDOC.RESTREGLERRDOC */
    private BigDecimal outstandingAmount;

    /** TBLREMDOC.NUMCPTE */
    private String accountNumber;

    /** TBLREMDOC.NOMEMETRECRDOC */
    private String counterpartyName;

    /** TBLREMDOC.DESCPRODRDOC */
    private String goodsDescription;

    /** TBLREMDOC.DTEOUVRDOC */
    private LocalDateTime openingDate;

    /** TBLREMDOC.DTEVALRDOC */
    private LocalDateTime valueDate;

    /** TBLREMDOC.DTECLORDOC */
    private LocalDateTime closingDate;
}
