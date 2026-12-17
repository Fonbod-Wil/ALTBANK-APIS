package org.altbankapi.k48.eod.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.eod.entity.id.AccountClosingConditionId;

/**
 * Maps table ALTBANK.COND_ARRETE_COMPTE (9 columns). PK: CODAGE, REFCONDARRETE, NUMCPTE, CODDEV.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "COND_ARRETE_COMPTE")
@Immutable
@IdClass(AccountClosingConditionId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountClosingCondition {

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "REFCONDARRETE")
    private String refcondarrete;

    @Id
    @Column(name = "NUMCPTE")
    private String numcpte;

    @Id
    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "DTECREAD")
    private LocalDateTime dtecread;

    @Column(name = "CODUTIMOD")
    private String codutimod;
}
