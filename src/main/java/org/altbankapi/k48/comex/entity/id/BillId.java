package org.altbankapi.k48.comex.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.EFFET: (NUMDOMEFFET, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BillId implements Serializable {
    private String numdomeffet;
    private String codage;
}
