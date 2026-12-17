package org.altbankapi.k48.compensation.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the compensation module. Main source: HISTO_CBIP_DETAIL. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CBIPTransactionDto {

    /** HISTO_CBIP_DETAIL.NUMERO */
    private BigDecimal number;

    /** HISTO_CBIP_DETAIL.NUMERO_IMPORT */
    private BigDecimal importNumber;

    /** HISTO_CBIP.DATE_IMPORT */
    private LocalDateTime importDate;

    /** HISTO_CBIP.REF_FICHIER_CBIP */
    private String fileReference;

    /** HISTO_CBIP.EMETTEUR */
    private String issuer;

    /** HISTO_CBIP_DETAIL.CODE_TYPE_TRANSACT */
    private String transactionTypeCode;

    /** HISTO_CBIP_DETAIL.DATE_TRANSACT */
    private LocalDateTime transactionDate;

    /** HISTO_CBIP_DETAIL.DATE_VALEUR */
    private LocalDateTime valueDate;

    /** HISTO_CBIP_DETAIL.NUMERO_COMPTE */
    private String accountNumber;

    /** HISTO_CBIP_DETAIL.CLE_COMPTE */
    private String accountKey;

    /** HISTO_CBIP_DETAIL.LIB_TRANSACT */
    private String label;

    /** HISTO_CBIP_DETAIL.MONTANT_XAF */
    private String amountXaf;

    /** HISTO_CBIP_DETAIL.MONTANT_EURO */
    private String amountEur;

    /** HISTO_CBIP_DETAIL.CODDEV */
    private String currencyCode;

    /** HISTO_CBIP_DETAIL.SENS_OPERATION */
    private String direction;

    /** HISTO_CBIP_DETAIL.STATUT */
    private String status;

    /** HISTO_CBIP_DETAIL.ERREUR */
    private String error;
}
