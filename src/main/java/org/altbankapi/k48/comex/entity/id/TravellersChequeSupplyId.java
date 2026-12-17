package org.altbankapi.k48.comex.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TBLAPPROTRAVELCHEQUE: (REFAPPROTC, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TravellersChequeSupplyId implements Serializable {
    private String refapprotc;
    private String codage;
}
