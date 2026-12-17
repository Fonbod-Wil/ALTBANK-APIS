package org.altbankapi.k48.reference.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.VILLE (7 columns). PK: CODVIL.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "VILLE")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Town {

    @Id
    @Column(name = "CODVIL")
    private String codvil;

    @Column(name = "NOMVIL")
    private String nomvil;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODPAYS")
    private String codpays;
}
