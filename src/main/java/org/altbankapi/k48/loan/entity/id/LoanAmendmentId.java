package org.altbankapi.k48.loan.entity.id;

import java.math.BigDecimal;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.AVENANT: (REFAVE, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanAmendmentId implements Serializable {
    private BigDecimal refave;
    private String codage;
}
