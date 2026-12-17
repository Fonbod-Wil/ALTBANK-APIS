package org.altbankapi.k48.customer.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.customer.entity.id.DirectorId;

/**
 * Maps table ALTBANK.BK_DIRIGEANT (8 columns). PK: CODCLIENT, ID_TIERS.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "BK_DIRIGEANT")
@Immutable
@IdClass(DirectorId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Director {

    @Id
    @Column(name = "CODCLIENT")
    private String codclient;

    @Id
    @Column(name = "ID_TIERS")
    private BigDecimal idTiers;

    @Column(name = "DIRECTOR")
    private String director;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;
}
