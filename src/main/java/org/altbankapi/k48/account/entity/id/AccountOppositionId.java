package org.altbankapi.k48.account.entity.id;

import java.math.BigDecimal;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.OPPO_CPTE: (CODAGE, REFOPPOCPTE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountOppositionId implements Serializable {
    private String codage;
    private BigDecimal refoppocpte;
}
