package org.altbankapi.k48.termdeposit.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the termdeposit module. Main source: BON_DE_CAISSE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CashCertificateDto {

    /** BON_DE_CAISSE.NUMBC */
    private String certificateNumber;

    /** BON_DE_CAISSE.CODAGE */
    private String branchCode;

    /** BON_DE_CAISSE.CODDEV */
    private String currencyCode;

    /** BON_DE_CAISSE.CODCLIENT */
    private String customerCode;

    /** BON_DE_CAISSE.CODTBC */
    private String typeCode;

    /** BON_DE_CAISSE.NOM_PORTEUR_BC */
    private String bearerName;

    /** BON_DE_CAISSE.BCNOMINATIF */
    private String registered;

    /** BON_DE_CAISSE.BCNANTI */
    private String pledged;

    /** BON_DE_CAISSE.MONTANTBC */
    private BigDecimal amount;

    /** BON_DE_CAISSE.TAUX_INTERETBC */
    private BigDecimal interestRate;

    /** BON_DE_CAISSE.ETATBC */
    private String status;

    /** BON_DE_CAISSE.SITUATIONBC */
    private String situation;

    /** BON_DE_CAISSE.DTEEFFETBC */
    private LocalDateTime effectiveDate;

    /** BON_DE_CAISSE.DTEECHBC */
    private LocalDateTime maturityDate;

    /** BON_DE_CAISSE.CUMULINTVERBC */
    private BigDecimal interestPaidToDate;

    /** BON_DE_CAISSE.CUMULTAXEPERBC */
    private BigDecimal taxToDate;
}
