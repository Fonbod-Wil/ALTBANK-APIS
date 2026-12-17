package org.altbankapi.k48.compensation.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.CPENS_CHEQUEGLOBAL (22 columns). PK: IDCHQGLOBAL.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "CPENS_CHEQUEGLOBAL")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompensationChequeBatch {

    @Id
    @Column(name = "IDCHQGLOBAL")
    private BigDecimal idchqglobal;

    @Column(name = "SENS")
    private BigDecimal sens;

    @Column(name = "CODECENTRE")
    private String codecentre;

    @Column(name = "CODEPAYS")
    private String codepays;

    @Column(name = "DATEGENERATION")
    private LocalDateTime dategeneration;

    @Column(name = "HEUREGENERATION")
    private String heuregeneration;

    @Column(name = "CODEVALEUR")
    private String codevaleur;

    @Column(name = "CODEPARTICIPANT")
    private String codeparticipant;

    @Column(name = "DATEPRESENTATION")
    private LocalDateTime datepresentation;

    @Column(name = "DATEPRESENTAPPLIQUE")
    private LocalDateTime datepresentapplique;

    @Column(name = "NUMEROREMISE")
    private BigDecimal numeroremise;

    @Column(name = "CODEENREG")
    private String codeenreg;

    @Column(name = "CODEDEVISE")
    private String codedevise;

    @Column(name = "NBRETOTAL")
    private BigDecimal nbretotal;

    @Column(name = "MONTANTTOTAL")
    private BigDecimal montanttotal;

    @Column(name = "ZONELIBRE")
    private String zonelibre;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "CODUTIMOD")
    private String codutimod;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "ETAT")
    private String etat;

    @Column(name = "CTRLLOT")
    private String ctrllot;
}
