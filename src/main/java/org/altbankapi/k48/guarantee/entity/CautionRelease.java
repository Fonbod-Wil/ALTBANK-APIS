package org.altbankapi.k48.guarantee.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.guarantee.entity.id.CautionReleaseId;

/**
 * Maps table ALTBANK.TBLLEVCAUTION (18 columns). PK: REFLEVCAUTION, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBLLEVCAUTION")
@Immutable
@IdClass(CautionReleaseId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CautionRelease {

    @Id
    @Column(name = "REFLEVCAUTION")
    private String reflevcaution;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "DTELEVCAUTION")
    private LocalDateTime dtelevcaution;

    @Column(name = "MONTLEVCAUTION")
    private BigDecimal montlevcaution;

    @Column(name = "EXTGARLEVCAUTION")
    private String extgarlevcaution;

    @Column(name = "MOTLEVCAUTION")
    private String motlevcaution;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "NUMCAUTION")
    private String numcaution;

    @Column(name = "TAUX_PENALITE")
    private BigDecimal tauxPenalite;

    @Column(name = "PENALITE")
    private BigDecimal penalite;

    @Column(name = "COMMISSION")
    private BigDecimal commission;

    @Column(name = "TAXECOMM")
    private BigDecimal taxecomm;

    @Column(name = "TAXEPENALITE")
    private BigDecimal taxepenalite;

    @Column(name = "ETATOPE")
    private String etatope;

    @Column(name = "MONTEXTCAUTION")
    private BigDecimal montextcaution;

    @Column(name = "CODOPE")
    private String codope;

    @Column(name = "CODTYPEOPE")
    private String codtypeope;
}
