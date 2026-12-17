package org.altbankapi.k48.cheque.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.CHEQUIER (23 columns). PK: REFCHR.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "CHEQUIER")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeBook {

    @Id
    @Column(name = "REFCHR")
    private String refchr;

    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "MINNUMCHQ")
    private String minnumchq;

    @Column(name = "MAXNUMCHQ")
    private String maxnumchq;

    @Column(name = "SITUATIONCHR")
    private String situationchr;

    @Column(name = "DTEPERSOCHR")
    private LocalDateTime dtepersochr;

    @Column(name = "DTEREMISECHR")
    private LocalDateTime dteremisechr;

    @Column(name = "FRAISREMISECHR")
    private BigDecimal fraisremisechr;

    @Column(name = "TAXEREMISECHR")
    private BigDecimal taxeremisechr;

    @Column(name = "NUMCPTEPER")
    private String numcpteper;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "REFTCHR")
    private String reftchr;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "NUM_DEMANDE")
    private String numDemande;

    @Column(name = "SITPRECED_CHR")
    private String sitprecedChr;

    @Column(name = "DTE_DESTRUCTION")
    private LocalDateTime dteDestruction;

    @Column(name = "NATCHR")
    private String natchr;

    @Column(name = "NUMCHEQUIER")
    private String numchequier;

    @Column(name = "NBRE_EDITER")
    private BigDecimal nbreEditer;

    @Column(name = "CODOPE")
    private String codope;

    @Column(name = "DTE_COMPTABLE_R")
    private LocalDateTime dteComptableR;
}
