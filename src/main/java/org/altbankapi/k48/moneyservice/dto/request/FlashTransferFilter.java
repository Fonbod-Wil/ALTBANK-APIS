package org.altbankapi.k48.moneyservice.dto.request;

import lombok.*;

/** Query parameters / command for the moneyservice module. Columns from BQ_DB_FLASH_TRANSFERT. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashTransferFilter {

    /** BQ_DB_FLASH_TRANSFERT.REFERENCE_NUMBER */
    private String referenceNumber;

    /** BQ_DB_FLASH_TRANSFERT.SENDER_PHONE */
    private String senderPhone;

    /** BQ_DB_FLASH_TRANSFERT.BENEF_PHONE */
    private String beneficiaryPhone;
}
