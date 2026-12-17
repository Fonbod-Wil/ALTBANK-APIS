package org.altbankapi.k48.moneyservice.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.moneyservice.entity.id.MoneyGramOperationId;

/**
 * Maps table ALTBANK.OPERATION_MONEYGRAM (51 columns). PK: REFOPEMNG, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "OPERATION_MONEYGRAM")
@Immutable
@IdClass(MoneyGramOperationId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MoneyGramOperation {

    @Id
    @Column(name = "REFOPEMNG")
    private String refopemng;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "CODCAIS")
    private String codcais;

    @Column(name = "CODTYPEOPE")
    private String codtypeope;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "MONTDEV")
    private BigDecimal montdev;

    @Column(name = "TOTAL_COMDEVNAT")
    private BigDecimal totalComdevnat;

    @Column(name = "TOTAL_TAXEDEVNAT")
    private BigDecimal totalTaxedevnat;

    @Column(name = "TOTAL_COMDEV")
    private BigDecimal totalComdev;

    @Column(name = "TOTAL_TAXEDEV")
    private BigDecimal totalTaxedev;

    @Column(name = "MNGNOM")
    private String mngnom;

    @Column(name = "ADRESSE_1")
    private String adresse1;

    @Column(name = "ADRESSE_2")
    private String adresse2;

    @Column(name = "NATPIECE")
    private String natpiece;

    @Column(name = "NUMPIECE")
    private String numpiece;

    @Column(name = "MOTIF")
    private String motif;

    @Column(name = "ARRONDI")
    private BigDecimal arrondi;

    @Column(name = "MONT_A_REMETTRE")
    private BigDecimal montARemettre;

    @Column(name = "MONT_EFF_REMIS")
    private BigDecimal montEffRemis;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTE_COMPTABLE")
    private LocalDateTime dteComptable;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "CODOPE")
    private String codope;

    @Column(name = "CODDEVMNG")
    private String coddevmng;

    @Column(name = "ETATOPE")
    private String etatope;

    @Column(name = "DTE_DELIVRANCE")
    private LocalDateTime dteDelivrance;

    @Column(name = "LIEUDELIVRANCE")
    private String lieudelivrance;

    @Column(name = "DTEVAL")
    private LocalDateTime dteval;

    @Column(name = "SENSMVTCPTE")
    private String sensmvtcpte;

    @Column(name = "SENSMVTCAIS")
    private String sensmvtcais;

    @Column(name = "MONTANT")
    private BigDecimal montant;

    @Column(name = "TOTAL_COM")
    private BigDecimal totalCom;

    @Column(name = "TOTAL_TAXE")
    private BigDecimal totalTaxe;

    @Column(name = "COURS_DEVCAIS")
    private BigDecimal coursDevcais;

    @Column(name = "COURS_DEVMNG")
    private BigDecimal coursDevmng;

    @Column(name = "MONTDEVNAT")
    private BigDecimal montdevnat;

    @Column(name = "TYPE_OPE")
    private String typeOpe;

    @Column(name = "ECART_REMIS_DEVNAT")
    private BigDecimal ecartRemisDevnat;

    @Column(name = "ECART_DEVNAT")
    private BigDecimal ecartDevnat;

    @Column(name = "ECART_DEV")
    private BigDecimal ecartDev;

    @Column(name = "ARRONDI_ECART_DEVNAT")
    private BigDecimal arrondiEcartDevnat;

    @Column(name = "NUMCPTE_ECART")
    private String numcpteEcart;

    @Column(name = "REGL_ECART")
    private String reglEcart;

    @Column(name = "CODCAIS_DEVNAT")
    private String codcaisDevnat;

    @Column(name = "CODDEVNAT")
    private String coddevnat;

    @Column(name = "CODPLC")
    private String codplc;

    @Column(name = "CODPAYS")
    private String codpays;

    @Column(name = "CODMOTIF")
    private String codmotif;

    @Column(name = "CODORG")
    private String codorg;
}
