package org.altbankapi.k48.comex.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TBLACHATTRAVELCHEQUE: (REFACHATTC, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TravellersChequePurchaseId implements Serializable {
    private String refachattc;
    private String codage;
}
