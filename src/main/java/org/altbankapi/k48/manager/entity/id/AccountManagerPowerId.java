package org.altbankapi.k48.manager.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.POUVOIRGESTIONNAIRE: (CODAGE, CODGEST). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountManagerPowerId implements Serializable {
    private String codage;
    private String codgest;
}
