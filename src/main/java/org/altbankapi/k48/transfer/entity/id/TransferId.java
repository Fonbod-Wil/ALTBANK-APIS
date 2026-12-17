package org.altbankapi.k48.transfer.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.VIREMENT: (REFVIR, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferId implements Serializable {
    private String refvir;
    private String codage;
}
