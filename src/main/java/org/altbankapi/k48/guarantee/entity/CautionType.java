package org.altbankapi.k48.guarantee.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.TBLTYPECAUTION (18 columns). PK: REFTYPECAUTION.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBLTYPECAUTION")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CautionType {

    @Id
    @Column(name = "REFTYPECAUTION")
    private String reftypecaution;

    @Column(name = "LIBTYPECAUTION")
    private String libtypecaution;

    @Column(name = "DTECRETYPE")
    private LocalDateTime dtecretype;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "DELAILEV")
    private BigDecimal delailev;

    @Column(name = "TERME")
    private String terme;

    @Column(name = "TYPEVALCOM")
    private String typevalcom;

    @Column(name = "VALCOM")
    private BigDecimal valcom;

    @Column(name = "TAUXPENAL")
    private BigDecimal tauxpenal;

    @Column(name = "VARVALPLUS")
    private BigDecimal varvalplus;

    @Column(name = "VARVALMOINS")
    private BigDecimal varvalmoins;

    @Column(name = "VALMIN")
    private BigDecimal valmin;

    @Column(name = "VALMAX")
    private BigDecimal valmax;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "RACCPTE_ENG")
    private String raccpteEng;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;
}
