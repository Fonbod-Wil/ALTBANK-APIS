package org.altbankapi.k48.moneyservice.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.FLASH_CASH: (NUMFC, REFTYPEFC, COUPFC). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlashCashId implements Serializable {
    private String numfc;
    private String reftypefc;
    private String coupfc;
}
