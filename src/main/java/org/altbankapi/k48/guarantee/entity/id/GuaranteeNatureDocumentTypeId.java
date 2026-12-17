package org.altbankapi.k48.guarantee.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.NATGARANTI_TYPEDOCUMENT: (CODNATGAR, CODTYPEDOC). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeNatureDocumentTypeId implements Serializable {
    private String codnatgar;
    private String codtypedoc;
}
