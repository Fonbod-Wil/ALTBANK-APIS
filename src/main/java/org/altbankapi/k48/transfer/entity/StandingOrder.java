package org.altbankapi.k48.transfer.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.transfer.entity.id.StandingOrderId;

/**
 * Maps table ALTBANK.VIREMENT_PERMANENT (15 columns). PK: REFVIR, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "VIREMENT_PERMANENT")
@Immutable
@IdClass(StandingOrderId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StandingOrder {

    @Id
    @Column(name = "REFVIR")
    private String refvir;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "DTEPREECHVIR")
    private LocalDateTime dtepreechvir;

    @Column(name = "DTEDEBSUSPVIRPERM")
    private LocalDateTime dtedebsuspvirperm;

    @Column(name = "DTEFINSUSPVIRPERM")
    private LocalDateTime dtefinsuspvirperm;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "NOMBRE_ECHEANCE")
    private BigDecimal nombreEcheance;

    @Column(name = "PERIODICITE_VIREMENT")
    private String periodiciteVirement;

    @Column(name = "ETAT_VIREMENT")
    private String etatVirement;

    @Column(name = "DATE_ARRET")
    private LocalDateTime dateArret;

    @Column(name = "USER_ARRETER")
    private String userArreter;

    @Column(name = "DTE_DER_EXEC")
    private LocalDateTime dteDerExec;

    @Column(name = "DTEECH")
    private LocalDateTime dteech;
}
