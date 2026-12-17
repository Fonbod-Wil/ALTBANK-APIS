package org.altbankapi.k48.eod.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.HIST_DATE_ARRETE: (REF_PERIODE, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClosingPeriodId implements Serializable {
    private String refPeriode;
    private String codage;
}
