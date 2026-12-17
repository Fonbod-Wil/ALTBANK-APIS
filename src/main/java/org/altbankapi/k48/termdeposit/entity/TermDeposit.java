package org.altbankapi.k48.termdeposit.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.termdeposit.entity.id.TermDepositId;

/**
 * Maps table ALTBANK.DAT (49 columns). PK: NUMDAT, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "DAT")
@Immutable
@IdClass(TermDepositId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TermDeposit {

    @Id
    @Column(name = "NUMDAT")
    private String numdat;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "DTEEXECDAT")
    private LocalDateTime dteexecdat;

    @Column(name = "DTEEFFETDAT")
    private LocalDateTime dteeffetdat;

    @Column(name = "DTEECHDAT")
    private LocalDateTime dteechdat;

    @Column(name = "MONTANT")
    private BigDecimal montant;

    @Column(name = "PERIODEVERINTDAT")
    private String periodeverintdat;

    @Column(name = "CAPITALISEINTDAT")
    private String capitaliseintdat;

    @Column(name = "PRELEVLIBDAT")
    private String prelevlibdat;

    @Column(name = "ETATDAT")
    private String etatdat;

    @Column(name = "DTEDERVERINTDAT")
    private LocalDateTime dtederverintdat;

    @Column(name = "CUMULINTVERDAT")
    private BigDecimal cumulintverdat;

    @Column(name = "CUMULTAXEPERDAT")
    private BigDecimal cumultaxeperdat;

    @Column(name = "CUMULPRELEVDAT")
    private BigDecimal cumulprelevdat;

    @Column(name = "PROVISIONNONEXTDAT")
    private String provisionnonextdat;

    @Column(name = "SITUATIONDAT")
    private String situationdat;

    @Column(name = "CODTDAT")
    private String codtdat;

    @Column(name = "CPTE_DEBITER")
    private String cpteDebiter;

    @Column(name = "CODDEV_CPTE_DB")
    private String coddevCpteDb;

    @Column(name = "CPTE_DAT")
    private String cpteDat;

    @Column(name = "CODDEV_CPTE_DAT")
    private String coddevCpteDat;

    @Column(name = "TAUX_INTERET")
    private BigDecimal tauxInteret;

    @Column(name = "NANTIDAT")
    private String nantidat;

    @Column(name = "MODCALINTDAT")
    private String modcalintdat;

    @Column(name = "INTERET_PRECOMPTE")
    private String interetPrecompte;

    @Column(name = "COMMISSION")
    private BigDecimal commission;

    @Column(name = "TAXE")
    private BigDecimal taxe;

    @Column(name = "DTECALCULPROVDAT")
    private LocalDateTime dtecalculprovdat;

    @Column(name = "PROVPASSERDAT")
    private BigDecimal provpasserdat;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTECOMPTABLE")
    private LocalDateTime dtecomptable;

    @Column(name = "NBMINJDAT")
    private BigDecimal nbminjdat;

    @Column(name = "NBMAXJDAT")
    private BigDecimal nbmaxjdat;

    @Column(name = "CODCLIENT")
    private String codclient;

    @Column(name = "NOUVDATEECH")
    private LocalDateTime nouvdateech;

    @Column(name = "TAUX_PEN_INT_PRE")
    private BigDecimal tauxPenIntPre;

    @Column(name = "COURSJOUNALIERS")
    private BigDecimal coursjounaliers;

    @Column(name = "PROVPASSERDEVNAT")
    private BigDecimal provpasserdevnat;

    @Column(name = "CUMLPRELEVDATDEVNAT")
    private BigDecimal cumlprelevdatdevnat;

    @Column(name = "CUMLINTVERDATDEVNAT")
    private BigDecimal cumlintverdatdevnat;

    @Column(name = "ETATTRAITEMENTDAT")
    private String etattraitementdat;

    @Column(name = "CPTE_INTERET")
    private String cpteInteret;

    @Column(name = "CODDEV_INT")
    private String coddevInt;

    @Column(name = "SITUATIONDAT_PRE")
    private String situationdatPre;

    @Column(name = "DTE_SAISIE")
    private LocalDateTime dteSaisie;

    @Column(name = "NUMCPTE_PROV_INT")
    private String numcpteProvInt;
}
