package org.altbankapi.k48.cash.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the cash module. Main source: OPERATIONS_CAISSES. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CashOperationDto {

    /** OPERATIONS_CAISSES.CODOPE */
    private String operationCode;

    /** OPERATIONS_CAISSES.CODAGE */
    private String branchCode;

    /** OPERATIONS_CAISSES.DTEJOUR */
    private LocalDateTime day;

    /** OPERATIONS_CAISSES.DTE_COMPTABLE */
    private LocalDateTime accountingDate;

    /** OPERATIONS_CAISSES.DTEVALEUR */
    private LocalDateTime valueDate;

    /** OPERATIONS_CAISSES.CODTYPEOPE */
    private String operationTypeCode;

    /** OPERATIONS_CAISSES.CODCAIS */
    private String cashDeskCode;

    /** OPERATIONS_CAISSES.NUMCPTE */
    private String accountNumber;

    /** OPERATIONS_CAISSES.CODDEVCPTE */
    private String accountCurrencyCode;

    /** OPERATIONS_CAISSES.CODISO_DEV */
    private String currencyIso;

    /** OPERATIONS_CAISSES.MONTBRUT_DEVOPE */
    private BigDecimal grossAmount;

    /** OPERATIONS_CAISSES.MONTNET_DEVOPE */
    private BigDecimal netAmount;

    /** OPERATIONS_CAISSES.MONTREEL_DEVOPE */
    private BigDecimal actualAmount;

    /** OPERATIONS_CAISSES.MONTBRUT_DEVCAIS */
    private BigDecimal grossAmountCash;

    /** OPERATIONS_CAISSES.MONTNET_DEVCAIS */
    private BigDecimal netAmountCash;

    /** OPERATIONS_CAISSES.MONTREEL_DEVCAIS */
    private BigDecimal actualAmountCash;

    /** OPERATIONS_CAISSES.MONTBRUT_DEVNAT */
    private BigDecimal grossAmountLocal;

    /** OPERATIONS_CAISSES.MONTNET_DEVNAT */
    private BigDecimal netAmountLocal;

    /** OPERATIONS_CAISSES.MONTREEL_DEVNAT */
    private BigDecimal actualAmountLocal;

    /** OPERATIONS_CAISSES.TAUX_CHGE */
    private BigDecimal exchangeRate;

    /** OPERATIONS_CAISSES.COMDEVOPE */
    private BigDecimal commission;

    /** OPERATIONS_CAISSES.TAXEDEVOPE */
    private BigDecimal tax;

    /** OPERATIONS_CAISSES.NOM_CLIENT */
    private String clientName;

    /** OPERATIONS_CAISSES.BENEFICIARE */
    private String beneficiary;

    /** OPERATIONS_CAISSES.LIBOPE */
    private String description;

    /** OPERATIONS_CAISSES.MOTIF */
    private String reason;

    /** OPERATIONS_CAISSES.ETATOPE */
    private String status;

    /** OPERATIONS_CAISSES.REFPIECE */
    private String pieceReference;

    /** OPERATIONS_CAISSES.CODUTI */
    private String userCode;
}
