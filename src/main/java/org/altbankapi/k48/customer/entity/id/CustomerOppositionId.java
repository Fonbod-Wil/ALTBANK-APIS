package org.altbankapi.k48.customer.entity.id;

import java.math.BigDecimal;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.OPPO_MUT: (REFOPPCLT, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerOppositionId implements Serializable {
    private BigDecimal refoppclt;
    private String codage;
}
