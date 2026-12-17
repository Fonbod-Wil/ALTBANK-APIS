package org.altbankapi.k48.moneyservice.entity.view;

import java.math.BigDecimal;
import lombok.*;

/**
 * Row model for ALTBANK.HT_BQ_DB_FLASH_TRANSFERT (table with no primary key, 1 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashTransferHistory {

    /** HT_BQ_DB_FLASH_TRANSFERT.TRANS_ID */
    private BigDecimal transId;
}
