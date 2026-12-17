package org.altbankapi.k48.guarantee.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.NATURE_GARANTI (14 columns). PK: CODNATGAR.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "NATURE_GARANTI")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeNature {

    @Id
    @Column(name = "CODNATGAR")
    private String codnatgar;

    @Column(name = "DESIGNATION")
    private String designation;

    @Column(name = "TYPNATGAR")
    private String typnatgar;

    @Column(name = "PROVENANCE")
    private String provenance;

    @Column(name = "MULTIGAR")
    private String multigar;

    @Column(name = "CODTYPEDOS")
    private String codtypedos;

    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "ID_NATGARBC")
    private BigDecimal idNatgarbc;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "TAUXDEDCREANCE")
    private BigDecimal tauxdedcreance;
}
