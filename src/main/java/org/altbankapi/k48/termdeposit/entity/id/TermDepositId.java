package org.altbankapi.k48.termdeposit.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.DAT: (NUMDAT, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TermDepositId implements Serializable {
    private String numdat;
    private String codage;
}
