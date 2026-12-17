package org.altbankapi.k48.guarantee.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.GARANTIE_DOCUMENT: (NUMGAR, CODAGE, CODDOC). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeDocumentId implements Serializable {
    private String numgar;
    private String codage;
    private String coddoc;
}
