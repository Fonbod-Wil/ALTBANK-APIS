package org.altbankapi.k48.reference.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.CBL_DEVISE (16 columns). PK: CURRENCY_CODE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "CBL_DEVISE")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CblCurrency {

    @Id
    @Column(name = "CURRENCY_CODE")
    private String currencyCode;

    @Column(name = "CURRENCY_ISO_CODE")
    private String currencyIsoCode;

    @Column(name = "CURRENCY_LABEL")
    private String currencyLabel;

    @Column(name = "DTE_COMPTABLE")
    private LocalDateTime dteComptable;

    @Column(name = "EXCHANGE_RATE")
    private BigDecimal exchangeRate;

    @Column(name = "USD_EXCHANGE_RATE")
    private BigDecimal usdExchangeRate;

    @Column(name = "NBREDECIMAL_USD")
    private BigDecimal nbredecimalUsd;

    @Column(name = "NBRE_DECIMAL")
    private BigDecimal nbreDecimal;

    @Column(name = "CONS_CURRENCY_CODE")
    private String consCurrencyCode;

    @Column(name = "CONS_EXCHANGE_RATE")
    private BigDecimal consExchangeRate;

    @Column(name = "CONS_NBREDECIMAL")
    private BigDecimal consNbredecimal;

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
