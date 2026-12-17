package org.altbankapi.k48.transfer.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.VIREMENT_PERMANENT: (REFVIR, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StandingOrderId implements Serializable {
    private String refvir;
    private String codage;
}
