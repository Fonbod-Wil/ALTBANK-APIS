package org.altbankapi.k48.cash.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.cash.entity.id.CashDeskDayId;

/**
 * Maps table ALTBANK.CAISSE_JOUR (20 columns). PK: CODCAIS, CODAGE, DTE_COMPTABLE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "CAISSE_JOUR")
@Immutable
@IdClass(CashDeskDayId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CashDeskDay {

    @Id
    @Column(name = "CODCAIS")
    private String codcais;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "DTE_COMPTABLE")
    private LocalDateTime dteComptable;

    @Column(name = "CODUTI_CAIS")
    private String codutiCais;

    @Column(name = "SOLDE_VEILLE")
    private BigDecimal soldeVeille;

    @Column(name = "SOLDE_AJUSTAGE")
    private BigDecimal soldeAjustage;

    @Column(name = "SOLDE_ARRETER")
    private BigDecimal soldeArreter;

    @Column(name = "SOLDE_INFOR")
    private BigDecimal soldeInfor;

    @Column(name = "SOLDE_APPROV")
    private BigDecimal soldeApprov;

    @Column(name = "AJUSTAGE_OK")
    private String ajustageOk;

    @Column(name = "CAISSE_AJUSTEE")
    private String caisseAjustee;

    @Column(name = "CAISSE_ARRETE")
    private String caisseArrete;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODUTI_AJUSTE")
    private String codutiAjuste;

    @Column(name = "CODUTI_ARRETE")
    private String codutiArrete;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "CODUTIMOD")
    private String codutimod;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;
}
