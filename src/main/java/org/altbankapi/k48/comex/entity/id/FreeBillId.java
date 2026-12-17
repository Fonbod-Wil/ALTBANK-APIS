package org.altbankapi.k48.comex.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TBLEFFETLIBRE: (REFEFF, CODAGE, NUMEFF). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FreeBillId implements Serializable {
    private String refeff;
    private String codage;
    private String numeff;
}
