package org.altbankapi.k48.reference.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.PAYS (11 columns). PK: CODPAYS.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "PAYS")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Country {

    @Id
    @Column(name = "CODPAYS")
    private String codpays;

    @Column(name = "CODISOPAYS")
    private String codisopays;

    @Column(name = "LIBCOURT")
    private String libcourt;

    @Column(name = "NOMPAYS")
    private String nompays;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "ZONECOPAYS")
    private String zonecopays;

    @Column(name = "CODISOPBC")
    private String codisopbc;

    @Column(name = "NOM_NATIONALITE")
    private String nomNationalite;

    @Column(name = "ISOCODE")
    private String isocode;
}
