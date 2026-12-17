package org.altbankapi.k48.regulatory.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the regulatory module. Main source: ALTCERBER.TBL_PERIODE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportingPeriodDto {

    /** ALTCERBER.TBL_PERIODE.REFPERIODE */
    private String reference;

    /** ALTCERBER.TBL_PERIODE.DTEDEBUT */
    private LocalDateTime startDate;

    /** ALTCERBER.TBL_PERIODE.DTEFIN */
    private LocalDateTime endDate;

    /** ALTCERBER.TBL_PERIODE.INTPERIODE */
    private String label;

    /** ALTCERBER.TBL_PERIODE.PERIODICITE */
    private String periodicity;

    /** ALTCERBER.TBL_PERIODE.NUMMOIS */
    private String month;

    /** ALTCERBER.TBL_PERIODE.VALIDE */
    private String valid;

    /** ALTCERBER.TBL_PERIODE.EXERCICE */
    private BigDecimal fiscalYear;

    /** ALTCERBER.TBL_PERIODE.PERIODE_COURANTE */
    private BigDecimal current;
}
