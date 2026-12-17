package org.altbankapi.k48.compensation.entity.id;

import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.COMPENSATION: (DTECOMPENSE, CODAGE, CODDEV, TYPECOMPENS). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompensationSessionId implements Serializable {
    private LocalDateTime dtecompense;
    private String codage;
    private String coddev;
    private String typecompens;
}
