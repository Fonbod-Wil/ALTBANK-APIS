package org.altbankapi.k48.comex.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TBLVENTETRAVELCHEQUE: (REFVENTETC, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TravellersChequeSaleId implements Serializable {
    private String refventetc;
    private String codage;
}
