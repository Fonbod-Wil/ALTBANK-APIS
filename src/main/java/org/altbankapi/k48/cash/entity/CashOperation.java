package org.altbankapi.k48.cash.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.cash.entity.id.CashOperationId;

/**
 * Maps table ALTBANK.OPERATIONS_CAISSES (69 columns). PK: CODOPE, CODAGE, DTEJOUR.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "OPERATIONS_CAISSES")
@Immutable
@IdClass(CashOperationId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CashOperation {

    @Id
    @Column(name = "CODOPE")
    private String codope;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "DTEJOUR")
    private LocalDateTime dtejour;

    @Column(name = "CODTYPEOPE")
    private String codtypeope;

    @Column(name = "CODCAIS_DEVNAT")
    private String codcaisDevnat;

    @Column(name = "NUMCPTE_CAISSE_DEVNAT")
    private String numcpteCaisseDevnat;

    @Column(name = "CODDEV_NAT")
    private String coddevNat;

    @Column(name = "CODCAIS")
    private String codcais;

    @Column(name = "NUMCPTE_CAISSE")
    private String numcpteCaisse;

    @Column(name = "CODDEVCAIS")
    private String coddevcais;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "CODDEVCPTE")
    private String coddevcpte;

    @Column(name = "CODAGEDEST")
    private String codagedest;

    @Column(name = "MONTBRUT_DEVNAT")
    private BigDecimal montbrutDevnat;

    @Column(name = "MONTNET_DEVNAT")
    private BigDecimal montnetDevnat;

    @Column(name = "MONTREEL_DEVNAT")
    private BigDecimal montreelDevnat;

    @Column(name = "MONTBRUT_DEVCAIS")
    private BigDecimal montbrutDevcais;

    @Column(name = "MONTNET_DEVCAIS")
    private BigDecimal montnetDevcais;

    @Column(name = "MONTREEL_DEVCAIS")
    private BigDecimal montreelDevcais;

    @Column(name = "MONTBRUT_DEVOPE")
    private BigDecimal montbrutDevope;

    @Column(name = "MONTNET_DEVOPE")
    private BigDecimal montnetDevope;

    @Column(name = "MONTREEL_DEVOPE")
    private BigDecimal montreelDevope;

    @Column(name = "NOM_CLIENT")
    private String nomClient;

    @Column(name = "ADR_CLIENT")
    private String adrClient;

    @Column(name = "DTEVALEUR")
    private LocalDateTime dtevaleur;

    @Column(name = "NBRE_DECIMAL_DEVNAT")
    private BigDecimal nbreDecimalDevnat;

    @Column(name = "NBRE_DECIMAL_DEV")
    private BigDecimal nbreDecimalDev;

    @Column(name = "TAUX_CHGE")
    private BigDecimal tauxChge;

    @Column(name = "MONT_ARRONDI")
    private BigDecimal montArrondi;

    @Column(name = "LIBOPE")
    private String libope;

    @Column(name = "CODISO_DEVNAT")
    private String codisoDevnat;

    @Column(name = "CODISO_DEV")
    private String codisoDev;

    @Column(name = "CODISO_DEVCPTE")
    private String codisoDevcpte;

    @Column(name = "LIBCAIS_DEVNAT")
    private String libcaisDevnat;

    @Column(name = "LIBCAIS")
    private String libcais;

    @Column(name = "DTE_COMPTABLE")
    private LocalDateTime dteComptable;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "ORIGINE_DESACORD")
    private String origineDesacord;

    @Column(name = "ECART_PAIEMENT")
    private BigDecimal ecartPaiement;

    @Column(name = "COURS_DEVCAIS")
    private BigDecimal coursDevcais;

    @Column(name = "COURS_DEVCPTE")
    private BigDecimal coursDevcpte;

    @Column(name = "ECART_REMI_DEVNAT")
    private BigDecimal ecartRemiDevnat;

    @Column(name = "ECART_PAIEMENTDEVNAT")
    private BigDecimal ecartPaiementdevnat;

    @Column(name = "ARRONDI_ECART_DEVNAT")
    private BigDecimal arrondiEcartDevnat;

    @Column(name = "NUMCPTE_ECART")
    private String numcpteEcart;

    @Column(name = "REGLEMNT_ECART")
    private String reglemntEcart;

    @Column(name = "COMDEVCAIS")
    private BigDecimal comdevcais;

    @Column(name = "TAXEDEVCAIS")
    private BigDecimal taxedevcais;

    @Column(name = "COMDEVNAT")
    private BigDecimal comdevnat;

    @Column(name = "TAXEDEVNAT")
    private BigDecimal taxedevnat;

    @Column(name = "COMDEVOPE")
    private BigDecimal comdevope;

    @Column(name = "TAXEDEVOPE")
    private BigDecimal taxedevope;

    @Column(name = "ETATOPE")
    private String etatope;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODUTIMOD")
    private String codutimod;

    @Column(name = "BENEFICIARE")
    private String beneficiare;

    @Column(name = "ADRESSEBENF")
    private String adressebenf;

    @Column(name = "MOTIF")
    private String motif;

    @Column(name = "EXECUTEAGEDEST")
    private String executeagedest;

    @Column(name = "REFPIECE")
    private String refpiece;

    @Column(name = "CODEDERO2")
    private String codedero2;

    @Column(name = "CODEDERO3")
    private String codedero3;

    @Column(name = "OPE_PAR_CHQ")
    private String opeParChq;

    @Column(name = "CODTYPECAR")
    private String codtypecar;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODPID")
    private String codpid;

    @Column(name = "NUMPIECE")
    private String numpiece;

    @Column(name = "REF_OPE")
    private String refOpe;

    @Column(name = "REF_CARTE")
    private String refCarte;
}
