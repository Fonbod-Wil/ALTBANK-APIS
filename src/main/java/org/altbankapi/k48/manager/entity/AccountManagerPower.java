package org.altbankapi.k48.manager.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.manager.entity.id.AccountManagerPowerId;

/**
 * Maps table ALTBANK.POUVOIRGESTIONNAIRE (14 columns). PK: CODAGE, CODGEST.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "POUVOIRGESTIONNAIRE")
@Immutable
@IdClass(AccountManagerPowerId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountManagerPower {

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "CODGEST")
    private String codgest;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "CODUTIMOD")
    private String codutimod;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "MNTFORPROV")
    private BigDecimal mntforprov;

    @Column(name = "MNTFORPESC")
    private BigDecimal mntforpesc;

    @Column(name = "MNTMAXAUTO")
    private BigDecimal mntmaxauto;

    @Column(name = "MNTMAXFORPROV")
    private BigDecimal mntmaxforprov;

    @Column(name = "CUMLMAXFORPROVJ")
    private BigDecimal cumlmaxforprovj;

    @Column(name = "CUMULFORPROVJGEST")
    private BigDecimal cumulforprovjgest;
}
