package org.altbankapi.k48.guarantee.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.GARANTIE: (NUMGAR, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeId implements Serializable {
    private String numgar;
    private String codage;
}
