package org.altbankapi.k48.transfer.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.VUE_VIRCOMPENSABLE (view, 48 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompensableTransferView {

    /** VUE_VIRCOMPENSABLE.REFVIR */
    private String refvir;

    /** VUE_VIRCOMPENSABLE.CODDEV */
    private String coddev;

    /** VUE_VIRCOMPENSABLE.MONTVIR */
    private BigDecimal montvir;

    /** VUE_VIRCOMPENSABLE.CODAGE */
    private String codage;

    /** VUE_VIRCOMPENSABLE.DTECOMPTABLE */
    private LocalDateTime dtecomptable;

    /** VUE_VIRCOMPENSABLE.CODDEST */
    private String coddest;

    /** VUE_VIRCOMPENSABLE.DTECOMPENS */
    private LocalDateTime dtecompens;

    /** VUE_VIRCOMPENSABLE.NUMCPTE_DB */
    private String numcpteDb;

    /** VUE_VIRCOMPENSABLE.CODDEV_DB */
    private String coddevDb;

    /** VUE_VIRCOMPENSABLE.MONTVIR_DEVDEB */
    private BigDecimal montvirDevdeb;

    /** VUE_VIRCOMPENSABLE.MNT_DEBIT */
    private BigDecimal mntDebit;

    /** VUE_VIRCOMPENSABLE.TYPEVIR */
    private String typevir;

    /** VUE_VIRCOMPENSABLE.DONNEUR_ORDRE */
    private String donneurOrdre;

    /** VUE_VIRCOMPENSABLE.CODBNK */
    private String codbnk;

    /** VUE_VIRCOMPENSABLE.CODGUICHET */
    private String codguichet;

    /** VUE_VIRCOMPENSABLE.CODAGEDEST */
    private String codagedest;

    /** VUE_VIRCOMPENSABLE.NUMCPTE_CR */
    private String numcpteCr;

    /** VUE_VIRCOMPENSABLE.CODDEV_CD */
    private String coddevCd;

    /** VUE_VIRCOMPENSABLE.MONTVIR_DEVCRED */
    private BigDecimal montvirDevcred;

    /** VUE_VIRCOMPENSABLE.MNT_CREDIT */
    private BigDecimal mntCredit;

    /** VUE_VIRCOMPENSABLE.NOM_BENEFICIAIRE */
    private String nomBeneficiaire;

    /** VUE_VIRCOMPENSABLE.NUMCPTE_BENEF */
    private String numcpteBenef;

    /** VUE_VIRCOMPENSABLE.NATVIR */
    private String natvir;

    /** VUE_VIRCOMPENSABLE.CODTYPEOPE */
    private String codtypeope;

    /** VUE_VIRCOMPENSABLE.CODOPE */
    private String codope;

    /** VUE_VIRCOMPENSABLE.ETATOPE */
    private String etatope;

    /** VUE_VIRCOMPENSABLE.NATVIRBC */
    private String natvirbc;

    /** VUE_VIRCOMPENSABLE.ADRESSE_ORD */
    private String adresseOrd;

    /** VUE_VIRCOMPENSABLE.ADRESSE_BENEF */
    private String adresseBenef;

    /** VUE_VIRCOMPENSABLE.MOTIF */
    private String motif;

    /** VUE_VIRCOMPENSABLE.TYPECOMPENS */
    private String typecompens;

    /** VUE_VIRCOMPENSABLE.REFECHVIR */
    private String refechvir;

    /** VUE_VIRCOMPENSABLE.REFDETAILVIR */
    private BigDecimal refdetailvir;

    /** VUE_VIRCOMPENSABLE.CODCLIENTOD */
    private String codclientod;

    /** VUE_VIRCOMPENSABLE.CODCLIENTBEN */
    private String codclientben;

    /** VUE_VIRCOMPENSABLE.FRAISBENFVIR */
    private String fraisbenfvir;

    /** VUE_VIRCOMPENSABLE.PRESENTER */
    private BigDecimal presenter;

    /** VUE_VIRCOMPENSABLE.DTEPRESENTATION */
    private LocalDateTime dtepresentation;

    /** VUE_VIRCOMPENSABLE.CODMOTIF_TELCOMPENS */
    private String codmotifTelcompens;

    /** VUE_VIRCOMPENSABLE.ENVOI_TELCOMPENS */
    private String envoiTelcompens;

    /** VUE_VIRCOMPENSABLE.CODCCOMPENS */
    private String codccompens;

    /** VUE_VIRCOMPENSABLE.CODPAYSDEST */
    private String codpaysdest;

    /** VUE_VIRCOMPENSABLE.MOTIFREPRESENT */
    private String motifrepresent;

    /** VUE_VIRCOMPENSABLE.CODAGETRANS */
    private String codagetrans;

    /** VUE_VIRCOMPENSABLE.REF_OPEBANK */
    private String refOpebank;

    /** VUE_VIRCOMPENSABLE.REFOPE_FCD */
    private String refopeFcd;

    /** VUE_VIRCOMPENSABLE.NUMERO_BL */
    private String numeroBl;

    /** VUE_VIRCOMPENSABLE.NOM_DECLARANT */
    private String nomDeclarant;
}
