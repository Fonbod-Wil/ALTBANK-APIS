package org.altbankapi.k48.cheque.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.DEMANDE_CHEQUIER: (NUMDEMANDE, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChequeBookRequestId implements Serializable {
    private String numdemande;
    private String codage;
}
