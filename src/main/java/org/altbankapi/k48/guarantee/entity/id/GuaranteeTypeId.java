package org.altbankapi.k48.guarantee.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TYPE_GARANTI: (CODTYPE_GAR, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeTypeId implements Serializable {
    private String codtypeGar;
    private String codage;
}
