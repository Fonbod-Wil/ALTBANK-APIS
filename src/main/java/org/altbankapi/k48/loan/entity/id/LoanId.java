package org.altbankapi.k48.loan.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.CREDIT: (REFCRED, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanId implements Serializable {
    private String refcred;
    private String codage;
}
