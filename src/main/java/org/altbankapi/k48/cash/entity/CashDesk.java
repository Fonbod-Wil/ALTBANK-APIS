package org.altbankapi.k48.cash.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.cash.entity.id.CashDeskId;

/**
 * Maps table ALTBANK.CAISSE (33 columns). PK: CODCAIS, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "CAISSE")
@Immutable
@IdClass(CashDeskId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CashDesk {

    @Id
    @Column(name = "CODCAIS")
    private String codcais;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "NOMCAIS")
    private String nomcais;

    @Column(name = "NUMCPTECAIS")
    private String numcptecais;

    @Column(name = "ETATCAIS")
    private String etatcais;

    @Column(name = "ARRCAIS")
    private String arrcais;

    @Column(name = "DIFFCAIS")
    private BigDecimal diffcais;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "NATURE_CAISSE")
    private String natureCaisse;

    @Column(name = "SOLDE_CAISSE")
    private BigDecimal soldeCaisse;

    @Column(name = "CAISSE_AJUSTEE")
    private String caisseAjustee;

    @Column(name = "AJUSTAGE_OK")
    private String ajustageOk;

    @Column(name = "NUMCPTE_EXEDANT")
    private String numcpteExedant;

    @Column(name = "GESTBILLETAGE")
    private String gestbilletage;

    @Column(name = "MTMAXDECAISSEMENT")
    private BigDecimal mtmaxdecaissement;

    @Column(name = "MTMAXENCAISSEMENT")
    private BigDecimal mtmaxencaissement;

    @Column(name = "ARRONDI")
    private String arrondi;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "PARDEFAUT")
    private String pardefaut;

    @Column(name = "SOLDE_ARRETE")
    private BigDecimal soldeArrete;

    @Column(name = "NUMCPTE_ARRONDI")
    private String numcpteArrondi;

    @Column(name = "SOLDE_INITIAL")
    private BigDecimal soldeInitial;

    @Column(name = "SOLDE_APPROV")
    private BigDecimal soldeApprov;

    @Column(name = "SOLDE_AJUST")
    private BigDecimal soldeAjust;

    @Column(name = "NUMCPTE_ARRONDI_MOINS")
    private String numcpteArrondiMoins;

    @Column(name = "NUMCPTE_ECARTPAIEMENT")
    private String numcpteEcartpaiement;

    @Column(name = "TYPECAIS")
    private String typecais;

    @Column(name = "NATCAISTC")
    private String natcaistc;

    @Column(name = "OUVERT_AUTO")
    private String ouvertAuto;

    @Column(name = "CAIS_BILLET_MUTILE")
    private String caisBilletMutile;
}
