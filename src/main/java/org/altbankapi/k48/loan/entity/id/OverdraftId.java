package org.altbankapi.k48.loan.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.DECOUVERT: (REFDEC, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OverdraftId implements Serializable {
    private String refdec;
    private String codage;
}
