package org.altbankapi.k48.guarantee.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TBLCAUTION: (NUMCAUTION, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CautionId implements Serializable {
    private String numcaution;
    private String codage;
}
