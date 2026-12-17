package org.altbankapi.k48.cash.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.TRANS_INTERCAISSE: (REF_TRANS, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InterCashTransferId implements Serializable {
    private String refTrans;
    private String codage;
}
