package org.altbankapi.k48.termdeposit.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TYPE_DAT: (CODTDAT, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TermDepositTypeId implements Serializable {
    private String codtdat;
    private String codage;
}
