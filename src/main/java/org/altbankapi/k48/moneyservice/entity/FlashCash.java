package org.altbankapi.k48.moneyservice.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.moneyservice.entity.id.FlashCashId;

/**
 * Maps table ALTBANK.FLASH_CASH (26 columns). PK: NUMFC, REFTYPEFC, COUPFC.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "FLASH_CASH")
@Immutable
@IdClass(FlashCashId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashCash {

    @Id
    @Column(name = "NUMFC")
    private String numfc;

    @Id
    @Column(name = "REFTYPEFC")
    private String reftypefc;

    @Id
    @Column(name = "COUPFC")
    private String coupfc;

    @Column(name = "ETATENTFC")
    private String etatentfc;

    @Column(name = "ETATACTFC")
    private String etatactfc;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODAGE_PAIE")
    private String codagePaie;

    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "VALCOUPFC")
    private BigDecimal valcoupfc;

    @Column(name = "NUMBORDAPPRO")
    private String numbordappro;

    @Column(name = "NUMBORDVENTE")
    private String numbordvente;

    @Column(name = "NUMBORDPAIE")
    private String numbordpaie;

    @Column(name = "NUMBORDOPPO")
    private String numbordoppo;

    @Column(name = "NUMBORDLEVOPPO")
    private String numbordlevoppo;

    @Column(name = "NUMBORDREGLE")
    private String numbordregle;

    @Column(name = "NUMBORDREPRISE")
    private String numbordreprise;

    @Column(name = "CODBANK")
    private String codbank;

    @Column(name = "CODGUICHETBNK")
    private String codguichetbnk;

    @Column(name = "DTEAPPRO")
    private LocalDateTime dteappro;

    @Column(name = "DTEREPRISE")
    private LocalDateTime dtereprise;

    @Column(name = "DTEOPPO")
    private LocalDateTime dteoppo;

    @Column(name = "DTELEVEOPPO")
    private LocalDateTime dteleveoppo;

    @Column(name = "DTEREMB")
    private LocalDateTime dteremb;

    @Column(name = "DTEVENTE")
    private LocalDateTime dtevente;

    @Column(name = "CODDEV")
    private String coddev;
}
