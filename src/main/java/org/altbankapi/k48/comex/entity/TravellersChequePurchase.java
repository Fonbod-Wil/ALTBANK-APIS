package org.altbankapi.k48.comex.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.comex.entity.id.TravellersChequePurchaseId;

/**
 * Maps table ALTBANK.TBLACHATTRAVELCHEQUE (46 columns). PK: REFACHATTC, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBLACHATTRAVELCHEQUE")
@Immutable
@IdClass(TravellersChequePurchaseId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TravellersChequePurchase {

    @Id
    @Column(name = "REFACHATTC")
    private String refachattc;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "ETATOPE")
    private String etatope;

    @Column(name = "DTEACHATTC")
    private LocalDateTime dteachattc;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "CODUTI_FOR")
    private String codutiFor;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODCAIS")
    private String codcais;

    @Column(name = "CODORGTC")
    private String codorgtc;

    @Column(name = "NUMCPTEDEB")
    private String numcptedeb;

    @Column(name = "NUMCPTECRE")
    private String numcptecre;

    @Column(name = "CODDEVDEB")
    private String coddevdeb;

    @Column(name = "CODDEVCRE")
    private String coddevcre;

    @Column(name = "CODDEVTC")
    private String coddevtc;

    @Column(name = "CODCAISTC")
    private String codcaistc;

    @Column(name = "CODCAIS_DEVNAT")
    private String codcaisDevnat;

    @Column(name = "NOMCLIENT")
    private String nomclient;

    @Column(name = "ADRESSE1")
    private String adresse1;

    @Column(name = "ADRESSE2")
    private String adresse2;

    @Column(name = "CODPID")
    private String codpid;

    @Column(name = "NATPID")
    private String natpid;

    @Column(name = "NUMPID")
    private String numpid;

    @Column(name = "DTEDELIV")
    private LocalDateTime dtedeliv;

    @Column(name = "LIEUDELIV")
    private String lieudeliv;

    @Column(name = "DTEVALEUR")
    private LocalDateTime dtevaleur;

    @Column(name = "MONTANT_TC")
    private BigDecimal montantTc;

    @Column(name = "MONTDEVCAIS")
    private BigDecimal montdevcais;

    @Column(name = "MONTNET_DEVCAIS")
    private BigDecimal montnetDevcais;

    @Column(name = "ARRONDI_DEVCAIS")
    private BigDecimal arrondiDevcais;

    @Column(name = "MONTEFF_DEVCAIS")
    private BigDecimal monteffDevcais;

    @Column(name = "ECART_DEVCAIS")
    private BigDecimal ecartDevcais;

    @Column(name = "ECART_DEVNAT")
    private BigDecimal ecartDevnat;

    @Column(name = "ARRONDI_ECART_DEVNAT")
    private BigDecimal arrondiEcartDevnat;

    @Column(name = "ECART_EFF_DEVNAT")
    private BigDecimal ecartEffDevnat;

    @Column(name = "COMM_DEVNAT")
    private BigDecimal commDevnat;

    @Column(name = "TAXE_DEVNAT")
    private BigDecimal taxeDevnat;

    @Column(name = "COMM_DEVCAIS")
    private BigDecimal commDevcais;

    @Column(name = "TAXE_DEVCAIS")
    private BigDecimal taxeDevcais;

    @Column(name = "TAUX_CHANGE")
    private BigDecimal tauxChange;

    @Column(name = "PARITE")
    private BigDecimal parite;

    @Column(name = "CODOPE")
    private String codope;

    @Column(name = "DTECOMPTABLE")
    private LocalDateTime dtecomptable;

    @Column(name = "CODTYPEOPE")
    private String codtypeope;

    @Column(name = "REGLECART")
    private String reglecart;

    @Column(name = "MOTIFDESACORD")
    private String motifdesacord;
}
