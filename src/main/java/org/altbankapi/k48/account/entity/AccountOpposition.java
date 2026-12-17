package org.altbankapi.k48.account.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.account.entity.id.AccountOppositionId;

/**
 * Maps table ALTBANK.OPPO_CPTE (11 columns). PK: CODAGE, REFOPPOCPTE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "OPPO_CPTE")
@Immutable
@IdClass(AccountOppositionId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountOpposition {

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "REFOPPOCPTE")
    private BigDecimal refoppocpte;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "DTEOPPOCPTE")
    private LocalDateTime dteoppocpte;

    @Column(name = "MOTOPPOCPTE")
    private String motoppocpte;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "SENS")
    private String sens;

    @Column(name = "CODTYPEOPP")
    private String codtypeopp;
}
