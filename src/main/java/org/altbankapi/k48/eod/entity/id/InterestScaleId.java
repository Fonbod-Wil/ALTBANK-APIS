package org.altbankapi.k48.eod.entity.id;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.ECHELLE_INTERET: (CODAGE, REFECRITURE, DTEECRITURE, CODOPE, NUMORDRE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InterestScaleId implements Serializable {
    private String codage;
    private BigDecimal refecriture;
    private LocalDateTime dteecriture;
    private String codope;
    private BigDecimal numordre;
}
