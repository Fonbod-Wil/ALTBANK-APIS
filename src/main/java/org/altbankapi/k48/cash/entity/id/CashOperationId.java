package org.altbankapi.k48.cash.entity.id;

import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.OPERATIONS_CAISSES: (CODOPE, CODAGE, DTEJOUR). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CashOperationId implements Serializable {
    private String codope;
    private String codage;
    private LocalDateTime dtejour;
}
