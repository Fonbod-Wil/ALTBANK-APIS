package org.altbankapi.k48.comex.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.*;

/** Response DTO for the comex module. Main source: TBLCREDOC. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LetterOfCreditDto {

    /** TBLCREDOC.REFCDOC */
    private String reference;

    /** TBLCREDOC.CODAGE */
    private String branchCode;

    /** TBLCREDOC.TYPECDOC */
    private String lcType;

    /** TBLCREDOC.CODDEVCDOC */
    private String currencyCode;

    /** TBLCREDOC.MONTCDOC */
    private BigDecimal amount;

    /** TBLCREDOC.MONTCPTECDOC */
    private BigDecimal accountAmount;

    /** TBLCREDOC.RESTREGLERCDOC */
    private BigDecimal outstandingAmount;

    /** TBLCREDOC.NUMCPTE */
    private String accountNumber;

    /** TBLCREDOC.NOMCLIBENCDOC */
    private String counterpartyName;

    /** TBLCREDOC.ADRCLIBENCDOC */
    private String counterpartyAddress;

    /** TBLCREDOC.CREDCONFIRMCDOC */
    private String confirmed;

    /** TBLCREDOC.CREDREVOCDOC */
    private String revocable;

    /** TBLCREDOC.ETATCDOC */
    private String status;

    /** TBLCREDOC.ETATREGCDOC */
    private String settlementStatus;

    /** TBLCREDOC.DESCPRODCDOC */
    private String goodsDescription;

    /** TBLCREDOC.DTEOUVCDOC */
    private LocalDateTime openingDate;

    /** TBLCREDOC.DTEVALIDCDOC */
    private LocalDateTime validityDate;

    /** TBLCREDOC.DTELIMITEXPCDOC */
    private LocalDateTime shipmentDeadline;

    /** TBLCREDOC.DTECLOCDOC */
    private LocalDateTime closingDate;

    private List<LcDocumentDto> documents;
}
