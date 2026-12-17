package org.altbankapi.k48.cash.entity.id;

import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.CAISSE_JOUR: (CODCAIS, CODAGE, DTE_COMPTABLE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CashDeskDayId implements Serializable {
    private String codcais;
    private String codage;
    private LocalDateTime dteComptable;
}
