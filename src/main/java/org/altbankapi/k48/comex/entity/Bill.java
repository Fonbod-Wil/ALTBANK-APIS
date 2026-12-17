package org.altbankapi.k48.comex.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.comex.entity.id.BillId;

/**
 * Maps table ALTBANK.EFFET (53 columns). PK: NUMDOMEFFET, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "EFFET")
@Immutable
@IdClass(BillId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Bill {

    @Id
    @Column(name = "NUMDOMEFFET")
    private String numdomeffet;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "NUMEFFET")
    private String numeffet;

    @Column(name = "MONTEFFET")
    private BigDecimal monteffet;

    @Column(name = "NUMCPTE_TIRE")
    private String numcpteTire;

    @Column(name = "NUMCPTE_TIREUR")
    private String numcpteTireur;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "ETATEFFET")
    private String etateffet;

    @Column(name = "TYPEEFFET")
    private String typeeffet;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "NOM_TIRE")
    private String nomTire;

    @Column(name = "NOM_TIREUR")
    private String nomTireur;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "TYPEDOM")
    private String typedom;

    @Column(name = "DTEDEBDOM")
    private LocalDateTime dtedebdom;

    @Column(name = "DTEFINDOM")
    private LocalDateTime dtefindom;

    @Column(name = "DTESAISIE")
    private LocalDateTime dtesaisie;

    @Column(name = "DTE_PRESENTA_EFFET")
    private LocalDateTime dtePresentaEffet;

    @Column(name = "CODMOTIFREJET")
    private String codmotifrejet;

    @Column(name = "REFDEACC")
    private String refdeacc;

    @Column(name = "COMMISSION")
    private BigDecimal commission;

    @Column(name = "TAXES")
    private BigDecimal taxes;

    @Column(name = "DTERETOUREFFET")
    private LocalDateTime dteretoureffet;

    @Column(name = "CODDEST")
    private String coddest;

    @Column(name = "CODAGEDEST")
    private String codagedest;

    @Column(name = "FRAIS_IMP_EMETTEUR")
    private BigDecimal fraisImpEmetteur;

    @Column(name = "FRAIS_IMP_REMETTANT")
    private BigDecimal fraisImpRemettant;

    @Column(name = "TAXE_IMP_EMETTEUR")
    private BigDecimal taxeImpEmetteur;

    @Column(name = "TAXE_IMP_REMETTANT")
    private BigDecimal taxeImpRemettant;

    @Column(name = "LIBCPTE_TIRE")
    private String libcpteTire;

    @Column(name = "LIBCPTE_TIREUR")
    private String libcpteTireur;

    @Column(name = "CODMUT")
    private String codmut;

    @Column(name = "ACCVISUEL")
    private String accvisuel;

    @Column(name = "ETATPRECEFFET")
    private String etatpreceffet;

    @Column(name = "PROVENANCE")
    private String provenance;

    @Column(name = "CODBNK")
    private String codbnk;

    @Column(name = "CODGUICHETBNK")
    private String codguichetbnk;

    @Column(name = "DTEREMISE_EFFET")
    private LocalDateTime dteremiseEffet;

    @Column(name = "ECHEANCE_EFFET")
    private LocalDateTime echeanceEffet;

    @Column(name = "AGIOS_AU_TIRE")
    private String agiosAuTire;

    @Column(name = "AGIOS_A_RETROCEDER")
    private String agiosARetroceder;

    @Column(name = "PRESENTE")
    private String presente;

    @Column(name = "MONTAGIOS")
    private BigDecimal montagios;

    @Column(name = "MONTTAXE_AGIOS")
    private BigDecimal monttaxeAgios;

    @Column(name = "BANKSHPLACEBNK")
    private String bankshplacebnk;

    @Column(name = "NBREJOURATTEENOIE")
    private BigDecimal nbrejouratteenoie;

    @Column(name = "NUMCPTE_ENG_TIREUR")
    private String numcpteEngTireur;

    @Column(name = "DELAI_ATT_IMP")
    private BigDecimal delaiAttImp;

    @Column(name = "DTEPRESENTATION_APPL")
    private LocalDateTime dtepresentationAppl;

    @Column(name = "TYPECOMPENS")
    private String typecompens;

    @Column(name = "ENVOI_TELCOMPENS")
    private String envoiTelcompens;

    @Column(name = "NATEFFBC")
    private String nateffbc;
}
