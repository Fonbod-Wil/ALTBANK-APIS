package org.altbankapi.k48.eod.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.eod.entity.id.InterestJournalId;

/**
 * Maps table ALTBANK.JOURNAL_INTERET (17 columns). PK: NUMCPTE, CODAGE, CODDEV, CODOPE, DTECOMPTABLE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "JOURNAL_INTERET")
@Immutable
@IdClass(InterestJournalId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterestJournal {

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
