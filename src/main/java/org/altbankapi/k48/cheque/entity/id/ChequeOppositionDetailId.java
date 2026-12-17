package org.altbankapi.k48.cheque.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.DETAIL_CHEQUE_OPPO: (CODAGE, REFDETAIL). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChequeOppositionDetailId implements Serializable {
    private String codage;
    private String refdetail;
}
