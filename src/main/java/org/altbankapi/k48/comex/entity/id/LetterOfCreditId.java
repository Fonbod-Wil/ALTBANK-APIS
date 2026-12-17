package org.altbankapi.k48.comex.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TBLCREDOC: (REFCDOC, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LetterOfCreditId implements Serializable {
    private String refcdoc;
    private String codage;
}
