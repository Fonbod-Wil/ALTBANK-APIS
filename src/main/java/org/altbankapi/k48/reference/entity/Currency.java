package org.altbankapi.k48.reference.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.DEVISE (17 columns). PK: CODDEV.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "DEVISE")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Currency {

    @Id
    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "LIBDEV")
    private String libdev;

    @Column(name = "LIBCOURTDEV")
    private String libcourtdev;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "EXPRESSION_TAUX")
    private String expressionTaux;

    @Column(name = "CODISODEV")
    private String codisodev;

    @Column(name = "NATURE_DEVISE")
    private String natureDevise;

    @Column(name = "PARITEDEV")
    private String paritedev;

    @Column(name = "TAUX_SUR_DEV_NAT")
    private BigDecimal tauxSurDevNat;

    @Column(name = "COMPENSABLE")
    private String compensable;

    @Column(name = "ARRONDI")
    private String arrondi;

    @Column(name = "NBREDECIMALMONT")
    private BigDecimal nbredecimalmont;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "INTERNALCOD")
    private String internalcod;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;
}
