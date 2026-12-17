package org.altbankapi.k48.account.entity.id;

import java.math.BigDecimal;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.MANDATAIRES: (CODAGE, CODMAND). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MandataryId implements Serializable {
    private String codage;
    private BigDecimal codmand;
}
