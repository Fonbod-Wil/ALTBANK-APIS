package org.altbankapi.k48.eod.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.COND_ARRETE (22 columns). PK: REFCONDARRETE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "COND_ARRETE")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClosingCondition {

    @Id
    @Column(name = "REFCONDARRETE")
    private String refcondarrete;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "TAUX_INT_DEB")
    private BigDecimal tauxIntDeb;

    @Column(name = "TAUX_INT_CRED")
    private BigDecimal tauxIntCred;

    @Column(name = "FRAIS_FIXES")
    private BigDecimal fraisFixes;

    @Column(name = "PRELEV_LIBERATOIRE")
    private String prelevLiberatoire;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODTAXE_COM")
    private String codtaxeCom;

    @Column(name = "CODTAXE_PRELEV")
    private String codtaxePrelev;

    @Column(name = "MONT_MIN_PRELEV")
    private BigDecimal montMinPrelev;

    @Column(name = "LIBCOND_ARRETE")
    private String libcondArrete;

    @Column(name = "PERIODARRETE")
    private String periodarrete;

    @Column(name = "MODCALINTCRED")
    private String modcalintcred;

    @Column(name = "MODCALINTDEB")
    private String modcalintdeb;

    @Column(name = "TAUX_COM_DEC")
    private BigDecimal tauxComDec;

    @Column(name = "TAUX_COM_MVT")
    private BigDecimal tauxComMvt;

    @Column(name = "MIN_COM_DEC")
    private BigDecimal minComDec;

    @Column(name = "MIN_COM_MVT")
    private BigDecimal minComMvt;

    @Column(name = "CODTAXE1")
    private String codtaxe1;

    @Column(name = "CODTAXE2")
    private String codtaxe2;

    @Column(name = "CODAGE")
    private String codage;
}
