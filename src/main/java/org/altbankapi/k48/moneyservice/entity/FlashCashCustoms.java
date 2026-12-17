package org.altbankapi.k48.moneyservice.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.BK_FLASH_CASH_DOUANE (13 columns). PK: NUMFCD.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "BK_FLASH_CASH_DOUANE")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashCashCustoms {

    @Id
    @Column(name = "NUMFCD")
    private String numfcd;

    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "ETAT_FCD")
    private String etatFcd;

    @Column(name = "ETATPRE_FCD")
    private String etatpreFcd;

    @Column(name = "VALEUR_FCD")
    private BigDecimal valeurFcd;

    @Column(name = "DTESIT_FCD")
    private LocalDateTime dtesitFcd;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "REFOPE_FCD")
    private String refopeFcd;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;
}
