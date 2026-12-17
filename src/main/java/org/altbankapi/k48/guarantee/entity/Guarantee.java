package org.altbankapi.k48.guarantee.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.guarantee.entity.id.GuaranteeId;

/**
 * Maps table ALTBANK.GARANTIE (26 columns). PK: NUMGAR, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "GARANTIE")
@Immutable
@IdClass(GuaranteeId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Guarantee {

    @Id
    @Column(name = "NUMGAR")
    private String numgar;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "SITUATION")
    private String situation;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODCLIENT")
    private String codclient;

    @Column(name = "REFDOSSIER")
    private String refdossier;

    @Column(name = "CODNATGAR")
    private String codnatgar;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "CODDEVCPTE")
    private String coddevcpte;

    @Column(name = "MONTANT")
    private BigDecimal montant;

    @Column(name = "DTEDEBUT")
    private LocalDateTime dtedebut;

    @Column(name = "DTEEXEC")
    private LocalDateTime dteexec;

    @Column(name = "RENOUVAUTO")
    private String renouvauto;

    @Column(name = "PERIODE")
    private BigDecimal periode;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "DTECREATION")
    private LocalDateTime dtecreation;

    @Column(name = "MONTANTAFF")
    private BigDecimal montantaff;

    @Column(name = "MONTANTACT")
    private BigDecimal montantact;

    @Column(name = "DTELEVEE")
    private LocalDateTime dtelevee;

    @Column(name = "PERIODEREOUV")
    private BigDecimal periodereouv;

    @Column(name = "REFGAR")
    private String refgar;

    @Column(name = "ID_QLFY_COL")
    private BigDecimal idQlfyCol;

    @Column(name = "NUM_ENREG_GAR")
    private String numEnregGar;
}
