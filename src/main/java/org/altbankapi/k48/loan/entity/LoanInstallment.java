package org.altbankapi.k48.loan.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.loan.entity.id.LoanInstallmentId;

/**
 * Maps table ALTBANK.ECHEANCE (49 columns). PK: CODECH, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "ECHEANCE")
@Immutable
@IdClass(LoanInstallmentId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanInstallment {

    @Id
    @Column(name = "CODECH")
    private BigDecimal codech;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "DTEECH")
    private LocalDateTime dteech;

    @Column(name = "MONTECH")
    private BigDecimal montech;

    @Column(name = "AMORTECH")
    private BigDecimal amortech;

    @Column(name = "MONTTAXEECH")
    private BigDecimal monttaxeech;

    @Column(name = "MONTINTTTCECH")
    private BigDecimal montintttcech;

    @Column(name = "MONTINTECH")
    private BigDecimal montintech;

    @Column(name = "ETATECH")
    private String etatech;

    @Column(name = "DTEPAIEECH")
    private LocalDateTime dtepaieech;

    @Column(name = "DTEIMPECH")
    private LocalDateTime dteimpech;

    @Column(name = "MONTINTRETECH")
    private BigDecimal montintretech;

    @Column(name = "MONTTAXERETECH")
    private BigDecimal monttaxeretech;

    @Column(name = "MONTCAPRESTECH")
    private BigDecimal montcaprestech;

    @Column(name = "REFAVE")
    private BigDecimal refave;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "NUMORDRE")
    private BigDecimal numordre;

    @Column(name = "AMORTPAYE")
    private BigDecimal amortpaye;

    @Column(name = "INTPAYE")
    private BigDecimal intpaye;

    @Column(name = "TAXEPAYE")
    private BigDecimal taxepaye;

    @Column(name = "COMENG")
    private BigDecimal comeng;

    @Column(name = "TAXECOMENG")
    private BigDecimal taxecomeng;

    @Column(name = "COMENGPAYE")
    private BigDecimal comengpaye;

    @Column(name = "TAXECOMENGPAYE")
    private BigDecimal taxecomengpaye;

    @Column(name = "TAXEDIFFCAP")
    private BigDecimal taxediffcap;

    @Column(name = "INTDIFFCAP")
    private BigDecimal intdiffcap;

    @Column(name = "TAXEDIFFREP")
    private BigDecimal taxediffrep;

    @Column(name = "INTDIFFREP")
    private BigDecimal intdiffrep;

    @Column(name = "INTRETARDPAYE")
    private BigDecimal intretardpaye;

    @Column(name = "TAXEINTERTARDPAYE")
    private BigDecimal taxeintertardpaye;

    @Column(name = "DTEDERCALPENALITE")
    private LocalDateTime dtedercalpenalite;

    @Column(name = "DTEATTIMP")
    private LocalDateTime dteattimp;

    @Column(name = "AMORTDIFFCAP")
    private BigDecimal amortdiffcap;

    @Column(name = "AMORTTAXEDIFFCAP")
    private BigDecimal amorttaxediffcap;

    @Column(name = "AMORTINTDIFFPAYE")
    private BigDecimal amortintdiffpaye;

    @Column(name = "AMORTTAXEDIFFPAYE")
    private BigDecimal amorttaxediffpaye;

    @Column(name = "ETAPETTE")
    private String etapette;

    @Column(name = "DTEDERTRAIT")
    private LocalDateTime dtedertrait;

    @Column(name = "INTERET_COURRUS")
    private BigDecimal interetCourrus;

    @Column(name = "TAX_INTCOURRUS")
    private BigDecimal taxIntcourrus;

    @Column(name = "INTECH_COURRUS_EXT")
    private String intechCourrusExt;

    @Column(name = "INTREP_EXTOURNE")
    private String intrepExtourne;

    @Column(name = "CUMUL_PROV_ECH")
    private BigDecimal cumulProvEch;

    @Column(name = "DTEDERCALPROV_ECH")
    private LocalDateTime dtedercalprovEch;

    @Column(name = "PROVECH_EXTOURNE")
    private String provechExtourne;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;
}
