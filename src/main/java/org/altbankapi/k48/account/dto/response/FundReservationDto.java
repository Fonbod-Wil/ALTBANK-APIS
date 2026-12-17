package org.altbankapi.k48.account.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the account module. Main source: RESERVATION_FOND. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FundReservationDto {

    /** RESERVATION_FOND.REF_RESERVATION */
    private String reference;

    /** RESERVATION_FOND.CODAGE */
    private String branchCode;

    /** RESERVATION_FOND.NUMCPTE */
    private String accountNumber;

    /** RESERVATION_FOND.CODDEV */
    private String currencyCode;

    /** RESERVATION_FOND.CODCLIENT */
    private String customerCode;

    /** RESERVATION_FOND.MONTANT_RESERVE */
    private BigDecimal amount;

    /** RESERVATION_FOND.COMMISSION */
    private BigDecimal commission;

    /** RESERVATION_FOND.TAXE */
    private BigDecimal tax;

    /** RESERVATION_FOND.ETAT_RESERVATION */
    private String status;

    /** RESERVATION_FOND.MOTIF */
    private String reason;

    /** RESERVATION_FOND.CODTYPEOPE */
    private String operationTypeCode;

    /** RESERVATION_FOND.DATE_RESERVATION */
    private LocalDateTime reservationDate;

    /** RESERVATION_FOND.DATE_LEVEE */
    private LocalDateTime releaseDate;

    /** RESERVATION_FOND.TRANS_ID */
    private BigDecimal transactionId;

    /** RESERVATION_FOND.REF_EBK */
    private String ebankingReference;
}
