package org.altbankapi.k48.comex.entity.id;

import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TBLDOCRECUCREDOC: (CODTYPEDOC, REFCDOC, CODAGE, DTERECEP). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LcReceivedDocumentId implements Serializable {
    private String codtypedoc;
    private String refcdoc;
    private String codage;
    private LocalDateTime dterecep;
}
