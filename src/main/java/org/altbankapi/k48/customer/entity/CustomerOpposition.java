package org.altbankapi.k48.customer.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.customer.entity.id.CustomerOppositionId;

/**
 * Maps table ALTBANK.OPPO_MUT (13 columns). PK: REFOPPCLT, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "OPPO_MUT")
@Immutable
@IdClass(CustomerOppositionId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerOpposition {

    @Id
    @Column(name = "REFOPPCLT")
    private BigDecimal refoppclt;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "CODMUT")
    private String codmut;

    @Column(name = "DTEOPPOMUT")
    private LocalDateTime dteoppomut;

    @Column(name = "MOTOPPOMUT")
    private String motoppomut;

    @Column(name = "SENSOPPO")
    private String sensoppo;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODTYPEOPP")
    private String codtypeopp;

    @Column(name = "CODDEVCPTE")
    private String coddevcpte;

    @Column(name = "CODAGECPTE")
    private String codagecpte;

    @Column(name = "NUMCPTE")
    private String numcpte;
}
