package org.altbankapi.k48.eod.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.COND_ARRETE_COMPTE: (CODAGE, REFCONDARRETE, NUMCPTE, CODDEV). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountClosingConditionId implements Serializable {
    private String codage;
    private String refcondarrete;
    private String numcpte;
    private String coddev;
}
