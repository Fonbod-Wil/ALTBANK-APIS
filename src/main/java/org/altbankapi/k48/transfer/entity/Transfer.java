package org.altbankapi.k48.transfer.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.altbankapi.k48.transfer.entity.id.TransferId;

/**
 * Maps table ALTBANK.VIREMENT (69 columns). PK: REFVIR, CODAGE.
 * Writable: used by createExternalTransfer.
 */
@Entity
@Table(name = "VIREMENT")
@IdClass(TransferId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transfer {

    @Id
    @Column(name = "REFVIR")
    private String refvir;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "MONTVIR")
    private BigDecimal montvir;

    @Column(name = "TYPEVIR")
    private String typevir;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MOTIF")
    private String motif;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTECOMP")
    private LocalDateTime dtecomp;

    @Column(name = "COMMISSION")
    private BigDecimal commission;

    @Column(name = "TAXE")
    private BigDecimal taxe;

    @Column(name = "CODDEST")
    private String coddest;

    @Column(name = "CPTEADEBITER")
    private String cpteadebiter;

    @Column(name = "CODDEV_CPTEDB")
    private String coddevCptedb;

    @Column(name = "MONTANTVIR_DEBIT")
    private BigDecimal montantvirDebit;

    @Column(name = "ADRBENEFVIR")
    private String adrbenefvir;

    @Column(name = "CODAGEDEST")
    private String codagedest;

    @Column(name = "CODBNK")
    private String codbnk;

    @Column(name = "CPTEACREDITER")
    private String cpteacrediter;

    @Column(name = "CODDEV_CPTCR")
    private String coddevCptcr;

    @Column(name = "MONTVIRCREDIT")
    private BigDecimal montvircredit;

    @Column(name = "DONNEUR_ORDRE")
    private String donneurOrdre;

    @Column(name = "BENEFICIAIRE")
    private String beneficiaire;

    @Column(name = "COMPTE_BENEF")
    private String compteBenef;

    @Column(name = "DOMICILIATION")
    private String domiciliation;

    @Column(name = "FRAISBENFVIR")
    private String fraisbenfvir;

    @Column(name = "CODTYPEOPE")
    private String codtypeope;

    @Column(name = "TAUX_CHANGE")
    private BigDecimal tauxChange;

    @Column(name = "PARITE")
    private BigDecimal parite;

    @Column(name = "SURHORSPLACE")
    private String surhorsplace;

    @Column(name = "COMPRISE_ENCHARGE")
    private String compriseEncharge;

    @Column(name = "NATVIR")
    private String natvir;

    @Column(name = "CODOPE")
    private String codope;

    @Column(name = "ETATVIR")
    private String etatvir;

    @Column(name = "DTEVALDB")
    private LocalDateTime dtevaldb;

    @Column(name = "DTEVALCR")
    private LocalDateTime dtevalcr;

    @Column(name = "CODGUICHET")
    private String codguichet;

    @Column(name = "COMPTABILSER")
    private String comptabilser;

    @Column(name = "CODCLIENTOD")
    private String codclientod;

    @Column(name = "CODCLIENTBEN")
    private String codclientben;

    @Column(name = "MONTVIR_DEVDEB")
    private BigDecimal montvirDevdeb;

    @Column(name = "MONTVIR_DEVCRED")
    private BigDecimal montvirDevcred;

    @Column(name = "FRAISPARVIRMULT")
    private String fraisparvirmult;

    @Column(name = "MODECOMP")
    private String modecomp;

    @Column(name = "NOMBRE")
    private BigDecimal nombre;

    @Column(name = "CODDERO")
    private String coddero;

    @Column(name = "EXECUTEAGEDEST")
    private String executeagedest;

    @Column(name = "MEMECLIENT")
    private String memeclient;

    @Column(name = "DTEEFFVIR_D")
    private LocalDateTime dteeffvirD;

    @Column(name = "CODOPE_D")
    private String codopeD;

    @Column(name = "CODTYPEOPE_D")
    private String codtypeopeD;

    @Column(name = "NATVIRBC")
    private String natvirbc;

    @Column(name = "ADRESSE_ORD")
    private String adresseOrd;

    @Column(name = "CODMOTIF_TELCOMPENS")
    private String codmotifTelcompens;

    @Column(name = "DTEPRESENTATION")
    private LocalDateTime dtepresentation;

    @Column(name = "PRESENTER")
    private BigDecimal presenter;

    @Column(name = "ENVOI_TELCOMPENS")
    private String envoiTelcompens;

    @Column(name = "MOTIFREPRESENT")
    private String motifrepresent;

    @Column(name = "LASTNATENVOI")
    private String lastnatenvoi;

    @Column(name = "TYPECOMPENS")
    private String typecompens;

    @Column(name = "LISTEOPPOCR")
    private String listeoppocr;

    @Column(name = "LISTEOPPO")
    private String listeoppo;

    @Column(name = "CODAGETRANS")
    private String codagetrans;

    @Column(name = "CODPRIORITE")
    private String codpriorite;

    @Column(name = "REF_OPEBANK")
    private String refOpebank;

    @Column(name = "REFOPE_FCD")
    private String refopeFcd;

    @Column(name = "NUMERO_BL")
    private String numeroBl;

    @Column(name = "NOM_DECLARANT")
    private String nomDeclarant;
}
