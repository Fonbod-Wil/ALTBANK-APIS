package org.altbankapi.k48.guarantee.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TBLLEVCAUTION: (REFLEVCAUTION, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CautionReleaseId implements Serializable {
    private String reflevcaution;
    private String codage;
}
