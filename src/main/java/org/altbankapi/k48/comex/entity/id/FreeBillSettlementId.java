package org.altbankapi.k48.comex.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TBLECHREGEFFETLIBRE: (REFREGEFF, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FreeBillSettlementId implements Serializable {
    private String refregeff;
    private String codage;
}
