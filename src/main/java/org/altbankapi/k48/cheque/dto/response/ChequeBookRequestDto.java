package org.altbankapi.k48.cheque.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the cheque module. Main source: DEMANDE_CHEQUIER. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeBookRequestDto {

    /** DEMANDE_CHEQUIER.NUMDEMANDE */
    private String requestNumber;

    /** DEMANDE_CHEQUIER.CODAGE */
    private String branchCode;

    /** DEMANDE_CHEQUIER.NUMCPTE */
    private String accountNumber;

    /** DEMANDE_CHEQUIER.CODDEV */
    private String currencyCode;

    /** DEMANDE_CHEQUIER.ETATDEM */
    private String status;

    /** DEMANDE_CHEQUIER.DTEDEMANDE */
    private LocalDateTime requestDate;

    /** DEMANDE_CHEQUIER.DTEANNUL */
    private LocalDateTime cancellationDate;

    /** DEMANDE_CHEQUIER.MODEMISDISPO */
    private String deliveryMode;

    /** DEMANDE_CHEQUIER.COMMISSION */
    private BigDecimal commission;

    /** DEMANDE_CHEQUIER.TAXE */
    private BigDecimal tax;

    /** DEMANDE_CHEQUIER.ADRESSE1 */
    private String address1;

    /** DEMANDE_CHEQUIER.ADRESSE2 */
    private String address2;

    /** DEMANDE_CHEQUIER.ADRESSE3 */
    private String address3;
}
