package org.altbankapi.k48.account.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the account module. Main source: HISTORIQUE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovementDto {

    /** HISTORIQUE.DTEECRITURE */
    private LocalDateTime entryDate;

    /** HISTORIQUE.DTEVALEUR */
    private LocalDateTime valueDate;

    /** HISTORIQUE.CODOPE */
    private String operationCode;

    /** HISTORIQUE.CODAGE */
    private String branchCode;

    /** HISTORIQUE.NUMORDRE */
    private BigDecimal lineNumber;

    /** HISTORIQUE.LIBELLE */
    private String description;

    /** HISTORIQUE.REFPIECE */
    private String pieceReference;

    /** HISTORIQUE.CODTYPEOPE */
    private String operationTypeCode;

    /** HISTORIQUE.CODJN */
    private String journalCode;

    /** HISTORIQUE.MONTANT_DEBIT */
    private BigDecimal debit;

    /** HISTORIQUE.MONTANT_CREDIT */
    private BigDecimal credit;

    /** HISTORIQUE.ETATECRITURE */
    private String status;

    /** HISTORIQUE.NUMCPTECTP */
    private String counterpartyAccount;

    /** HISTORIQUE.NOMCLT_ORD */
    private String originatorName;

    /** HISTORIQUE.NOMCLT_BENF */
    private String beneficiaryName;

    /** HISTORIQUE.MOTIF */
    private String reason;

    /** computed in the service */
    private BigDecimal runningBalance;
}
