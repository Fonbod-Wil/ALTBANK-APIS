package org.altbankapi.k48.cash.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.CAISSE: (CODCAIS, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CashDeskId implements Serializable {
    private String codcais;
    private String codage;
}
