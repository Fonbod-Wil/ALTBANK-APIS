package org.altbankapi.k48.comex.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TBLREMDOC: (REFRDOC, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DocumentaryCollectionId implements Serializable {
    private String refrdoc;
    private String codage;
}
