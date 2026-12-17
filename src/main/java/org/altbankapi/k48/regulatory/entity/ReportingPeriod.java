package org.altbankapi.k48.regulatory.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTCERBER.TBL_PERIODE (13 columns). PK: REFPERIODE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBL_PERIODE", schema = "ALTCERBER")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportingPeriod {

    @Id
    @Column(name = "REFPERIODE")
    private String refperiode;

    @Column(name = "DTEDEBUT")
    private LocalDateTime dtedebut;

    @Column(name = "DTEFIN")
    private LocalDateTime dtefin;

    @Column(name = "INTPERIODE")
    private String intperiode;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "CODUTIMOD")
    private String codutimod;

    @Column(name = "DTEDERMODIF")
    private LocalDateTime dtedermodif;

    @Column(name = "PERIODICITE")
    private String periodicite;

    @Column(name = "NUMMOIS")
    private String nummois;

    @Column(name = "VALIDE")
    private String valide;

    @Column(name = "EXERCICE")
    private BigDecimal exercice;

    @Column(name = "PERIODE_COURANTE")
    private BigDecimal periodeCourante;
}
