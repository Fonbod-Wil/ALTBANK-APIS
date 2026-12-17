package org.altbankapi.k48.loan.entity.id;

import java.math.BigDecimal;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.ECHEANCE: (CODECH, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanInstallmentId implements Serializable {
    private BigDecimal codech;
    private String codage;
}
