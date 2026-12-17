package org.altbankapi.k48.customer.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.customer.entity.id.BeneficiaryId;

/**
 * Maps table ALTBANK.BK_AYANT_DROIT (7 columns). PK: CODCLIENT, ID_TIERS.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "BK_AYANT_DROIT")
@Immutable
@IdClass(BeneficiaryId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Beneficiary {

    @Id
    @Column(name = "CODCLIENT")
    private String codclient;

    @Id
    @Column(name = "ID_TIERS")
    private BigDecimal idTiers;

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
