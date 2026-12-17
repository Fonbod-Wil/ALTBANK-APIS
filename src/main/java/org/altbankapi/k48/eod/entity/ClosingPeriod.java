package org.altbankapi.k48.eod.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.eod.entity.id.ClosingPeriodId;

/**
 * Maps table ALTBANK.HIST_DATE_ARRETE (3 columns). PK: REF_PERIODE, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "HIST_DATE_ARRETE")
@Immutable
@IdClass(ClosingPeriodId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClosingPeriod {

    @Id
    @Column(name = "REF_PERIODE")
    private String refPeriode;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "LIB_PERIODE")
    private String libPeriode;
}
