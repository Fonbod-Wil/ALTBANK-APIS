package org.altbankapi.k48.account.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.COMPTES: (NUMCPTE, CODDEV, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountId implements Serializable {
    private String numcpte;
    private String coddev;
    private String codage;
}
