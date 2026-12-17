package org.altbankapi.k48.termdeposit.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.termdeposit.entity.id.TermDepositTypeId;

/**
 * Maps table ALTBANK.TYPE_DAT (20 columns). PK: CODTDAT, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TYPE_DAT")
@Immutable
@IdClass(TermDepositTypeId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TermDepositType {

    @Id
    @Column(name = "CODTDAT")
    private String codtdat;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "LIBTDAT")
    private String libtdat;

    @Column(name = "DUREMINMOISTDAT")
    private BigDecimal dureminmoistdat;

    @Column(name = "DUREMAXMOISTDAT")
    private BigDecimal duremaxmoistdat;

    @Column(name = "NBMINJTDAT")
    private BigDecimal nbminjtdat;

    @Column(name = "NBMAXJTDAT")
    private BigDecimal nbmaxjtdat;

    @Column(name = "DELAIRENOUTDAT")
    private BigDecimal delairenoutdat;

    @Column(name = "NCALCULINTTDAT")
    private String ncalculinttdat;

    @Column(name = "MODCALINTPRETDAT")
    private String modcalintpretdat;

    @Column(name = "DESACCPROBLOTDAT")
    private String desaccproblotdat;

    @Column(name = "REMUNERETDAT")
    private String remuneretdat;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "GENERE_PROVDAT")
    private String genereProvdat;

    @Column(name = "PLMINTDAT")
    private BigDecimal plmintdat;

    @Column(name = "PLMAXTDAT")
    private BigDecimal plmaxtdat;

    @Column(name = "TAUXPENALITE")
    private BigDecimal tauxpenalite;

    @Column(name = "TAUX_PEN_INTPRE")
    private BigDecimal tauxPenIntpre;
}
