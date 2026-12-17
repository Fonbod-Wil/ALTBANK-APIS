package org.altbankapi.k48.customer.entity.id;

import java.math.BigDecimal;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.BK_AYANT_DROIT: (CODCLIENT, ID_TIERS). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BeneficiaryId implements Serializable {
    private String codclient;
    private BigDecimal idTiers;
}
