package org.altbankapi.k48.compensation.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.compensation.entity.id.CompensationSessionId;

/**
 * Maps table ALTBANK.COMPENSATION (21 columns). PK: DTECOMPENSE, CODAGE, CODDEV, TYPECOMPENS.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "COMPENSATION")
@Immutable
@IdClass(CompensationSessionId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompensationSession {

    @Id
    @Column(name = "DTECOMPENSE")
    private LocalDateTime dtecompense;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "CODDEV")
    private String coddev;

    @Id
    @Column(name = "TYPECOMPENS")
    private String typecompens;

    @Column(name = "MONT_CHQ_PRE")
    private BigDecimal montChqPre;

    @Column(name = "MONT_CHQ_REC")
    private BigDecimal montChqRec;

    @Column(name = "MONT_EFF_PRE")
    private BigDecimal montEffPre;

    @Column(name = "MONT_EFF_REC")
    private BigDecimal montEffRec;

    @Column(name = "MONT_VIREMENT_PRE")
    private BigDecimal montVirementPre;

    @Column(name = "MONT_VIREMENT_REC")
    private BigDecimal montVirementRec;

    @Column(name = "SOLDEBC")
    private BigDecimal soldebc;

    @Column(name = "ETATCOMP")
    private String etatcomp;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "NBRE_CHQ_PRE")
    private BigDecimal nbreChqPre;

    @Column(name = "NBRE_CHQ_REC")
    private BigDecimal nbreChqRec;

    @Column(name = "NBRE_EFF_PRE")
    private BigDecimal nbreEffPre;

    @Column(name = "NBRE_EFF_REC")
    private BigDecimal nbreEffRec;

    @Column(name = "NBRE_VIR_PRE")
    private BigDecimal nbreVirPre;

    @Column(name = "NBRE_VIR_REC")
    private BigDecimal nbreVirRec;
}
