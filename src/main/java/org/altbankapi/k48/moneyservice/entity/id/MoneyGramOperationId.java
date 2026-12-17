package org.altbankapi.k48.moneyservice.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.OPERATION_MONEYGRAM: (REFOPEMNG, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MoneyGramOperationId implements Serializable {
    private String refopemng;
    private String codage;
}
