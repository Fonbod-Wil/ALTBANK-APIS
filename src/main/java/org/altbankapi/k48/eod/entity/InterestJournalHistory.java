package org.altbankapi.k48.eod.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.eod.entity.id.InterestJournalHistoryId;

/**
 * Maps table ALTBANK.HIST_JOURNAL_INTERET (18 columns). PK: NUMCPTE, CODAGE, CODDEV, REF_PERIODE, CODOPE, DTECOMPTABLE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "HIST_JOURNAL_INTERET")
@Immutable
@IdClass(InterestJournalHistoryId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterestJournalHistory {

    @Id
    @Column(name = "NUMCPTE")
    private String numcpte;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "CODDEV")
    private String coddev;

    @Id
    @Column(name = "REF_PERIODE")
    private String refPeriode;

    @Id
    @Column(name = "CODOPE")
    private String codope;

    @Id
    @Column(name = "DTECOMPTABLE")
    private LocalDateTime dtecomptable;

    @Column(name = "DTE_VALEUR")
    private LocalDateTime dteValeur;

    @Column(name = "INTERET_DEBITEUR")
    private BigDecimal interetDebiteur;

    @Column(name = "INTERET_CREDITEUR")
    private BigDecimal interetCrediteur;

    @Column(name = "DTEJOUR")
    private LocalDateTime dtejour;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "TPRCM")
    private BigDecimal tprcm;

    @Column(name = "FRAIS_FIXE")
    private BigDecimal fraisFixe;

    @Column(name = "COM_DECOUVERT")
    private BigDecimal comDecouvert;

    @Column(name = "COM_MOUVEMENT")
    private BigDecimal comMouvement;

    @Column(name = "TVA")
    private BigDecimal tva;

    @Column(name = "ETATECRITURE")
    private String etatecriture;
}
