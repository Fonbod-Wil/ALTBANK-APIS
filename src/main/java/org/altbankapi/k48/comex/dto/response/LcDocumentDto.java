package org.altbankapi.k48.comex.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the comex module. Main source: TBLDOCRECUCREDOC. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LcDocumentDto {

    /** TBLDOCRECUCREDOC.CODTYPEDOC */
    private String documentTypeCode;

    /** TBLDOCRECUCREDOC.TYPEDOC */
    private String documentType;

    /** TBLDOCRECUCREDOC.NBREXPRECU */
    private BigDecimal copiesReceived;

    /** TBLDOCRECUCREDOC.NBREXPTOT */
    private BigDecimal copiesExpected;

    /** TBLDOCRECUCREDOC.OBLIGATOIRE */
    private String mandatory;

    /** TBLDOCRECUCREDOC.CONFORME */
    private String compliant;

    /** TBLDOCRECUCREDOC.RESERVE */
    private String reservation;

    /** TBLDOCRECUCREDOC.DTERECEP */
    private LocalDateTime receiptDate;
}
