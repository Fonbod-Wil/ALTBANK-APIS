package org.altbankapi.k48.moneyservice.dto.response;

import java.math.BigDecimal;
import lombok.*;

/** Response DTO for the moneyservice module. Main source: BQ_DB_FLASH_TRANSFERT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashTransferDto {

    /** BQ_DB_FLASH_TRANSFERT.TRANS_ID */
    private BigDecimal transactionId;

    /** BQ_DB_FLASH_TRANSFERT.REFERENCE_NUMBER */
    private String referenceNumber;

    /** BQ_DB_FLASH_TRANSFERT.BENEF_NAME */
    private String beneficiaryName;

    /** BQ_DB_FLASH_TRANSFERT.BENEF_PHONE */
    private String beneficiaryPhone;

    /** BQ_DB_FLASH_TRANSFERT.SENDER_PHONE */
    private String senderPhone;

    /** BQ_DB_FLASH_TRANSFERT.SENDER_COUNTRY */
    private String senderCountry;

    /** BQ_DB_FLASH_TRANSFERT.SENDER_CURR */
    private String senderCurrency;

    /** BQ_DB_FLASH_TRANSFERT.RECEIVER_COUNTRY */
    private String receiverCountry;

    /** BQ_DB_FLASH_TRANSFERT.RECEIVER_CURRENCY */
    private String receiverCurrency;

    /** BQ_DB_FLASH_TRANSFERT.MONT_FRAIS */
    private BigDecimal fees;
}
