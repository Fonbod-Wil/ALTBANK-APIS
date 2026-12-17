package org.altbankapi.k48.comex.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TBLDOCATTCREDOC: (CODTYPEDOC, REFCDOC, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LcExpectedDocumentId implements Serializable {
    private String codtypedoc;
    private String refcdoc;
    private String codage;
}
