package org.altbankapi.k48.eod.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.PROG_FIN_JOURNEE: (REFPROG, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EodProgramId implements Serializable {
    private String refprog;
    private String codage;
}
