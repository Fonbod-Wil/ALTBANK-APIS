package org.altbankapi.k48.loan.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the loan module. Main source: DECOUVERT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OverdraftDto {

    /** DECOUVERT.REFDEC */
    private String reference;

    /** DECOUVERT.CODAGE */
    private String branchCode;

    /** DECOUVERT.NUMCPTE */
    private String accountNumber;

    /** DECOUVERT.CODDEV */
    private String currencyCode;

    /** DECOUVERT.ETATDEC */
    private String status;

    /** DECOUVERT.MONTANT */
    private BigDecimal amount;

    /** DECOUVERT.MONT_DECUTI */
    private BigDecimal usedAmount;

    /** DECOUVERT.TAUX_DVERT */
    private BigDecimal rate;

    /** DECOUVERT.TEG */
    private BigDecimal teg;

    /** DECOUVERT.COMDEC */
    private BigDecimal commission;

    /** DECOUVERT.TAXEDEC */
    private BigDecimal tax;

    /** DECOUVERT.MOTIFDEC */
    private String reason;

    /** DECOUVERT.DTEDEC */
    private LocalDateTime creationDate;

    /** DECOUVERT.DTEDEBDEC */
    private LocalDateTime startDate;

    /** DECOUVERT.DTEFINDEC */
    private LocalDateTime endDate;

    /** DECOUVERT.DTELEV */
    private LocalDateTime releaseDate;

    /** DECOUVERT.CODTYPECRED */
    private String loanTypeCode;
}
