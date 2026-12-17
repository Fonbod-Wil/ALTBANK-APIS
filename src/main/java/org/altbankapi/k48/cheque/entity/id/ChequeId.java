package org.altbankapi.k48.cheque.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.CHEQUE: (NUMCHQ, CODBNK). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChequeId implements Serializable {
    private String numchq;
    private String codbnk;
}
