package org.altbankapi.k48.comex.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TBLTRAVELCHEQUE: (NUMTC, CODAGE, CODORGTC). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TravellersChequeId implements Serializable {
    private String numtc;
    private String codage;
    private String codorgtc;
}
