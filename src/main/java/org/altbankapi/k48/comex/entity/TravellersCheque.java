package org.altbankapi.k48.comex.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.comex.entity.id.TravellersChequeId;

/**
 * Maps table ALTBANK.TBLTRAVELCHEQUE (26 columns). PK: NUMTC, CODAGE, CODORGTC.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBLTRAVELCHEQUE")
@Immutable
@IdClass(TravellersChequeId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TravellersCheque {

    @Id
    @Column(name = "NUMTC")
    private String numtc;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "CODORGTC")
    private String codorgtc;

    @Column(name = "CODALPHANUMTC")
    private String codalphanumtc;

    @Column(name = "ETATPRETC")
    private String etatpretc;

    @Column(name = "ETATTC")
    private String etattc;

    @Column(name = "VALTC")
    private BigDecimal valtc;

    @Column(name = "DTESITTC")
    private LocalDateTime dtesittc;

    @Column(name = "MOTOPPOTC")
    private String motoppotc;

    @Column(name = "DTEOPPOTC")
    private LocalDateTime dteoppotc;

    @Column(name = "UTIOPPOTC")
    private String utioppotc;

    @Column(name = "MOTLEVOPPOTC")
    private String motlevoppotc;

    @Column(name = "DTELEVOPPOTC")
    private LocalDateTime dtelevoppotc;

    @Column(name = "UTILEVOPPOTC")
    private String utilevoppotc;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "REFAPPROTC")
    private String refapprotc;

    @Column(name = "REFVENTETC")
    private String refventetc;

    @Column(name = "REFACHATTC")
    private String refachattc;

    @Column(name = "REFOPPOTC")
    private String refoppotc;

    @Column(name = "ORIGINAPPROVTC")
    private String originapprovtc;

    @Column(name = "CODAGEPROV")
    private String codageprov;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "REFAPPROAGETC")
    private String refapproagetc;

    @Column(name = "CODCAIS")
    private String codcais;

    @Column(name = "ENCAISOUAGE")
    private String encaisouage;
}
