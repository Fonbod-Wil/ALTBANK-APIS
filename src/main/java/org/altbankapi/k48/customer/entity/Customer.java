package org.altbankapi.k48.customer.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.MUTUALISTES (52 columns). PK: CODMUT.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "MUTUALISTES")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @Column(name = "CODMUT")
    private String codmut;

    @Column(name = "DTEADHESION")
    private LocalDateTime dteadhesion;

    @Column(name = "TAXEMUT")
    private String taxemut;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "REFBANMUT")
    private String refbanmut;

    @Column(name = "TYPEMUT")
    private String typemut;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "NUMORDRE")
    private String numordre;

    @Column(name = "NOMCLT")
    private String nomclt;

    @Column(name = "PRENOMCLT")
    private String prenomclt;

    @Column(name = "ADRESSECLT")
    private String adresseclt;

    @Column(name = "CODEPOSTALCLT")
    private String codepostalclt;

    @Column(name = "CONTACTCLT")
    private String contactclt;

    @Column(name = "PHONE1CLT")
    private String phone1clt;

    @Column(name = "PHONE2CLT")
    private String phone2clt;

    @Column(name = "TELEXCLT")
    private String telexclt;

    @Column(name = "FAXCLT")
    private String faxclt;

    @Column(name = "NUMCONTRCLT")
    private String numcontrclt;

    @Column(name = "NUMCASIERCCLT")
    private String numcasiercclt;

    @Column(name = "INTERDITCHRCLT")
    private String interditchrclt;

    @Column(name = "E_MAILCLT")
    private String eMailclt;

    @Column(name = "REFVILLE")
    private String refville;

    @Column(name = "REFNATIONBC")
    private String refnationbc;

    @Column(name = "CODPAYS")
    private String codpays;

    @Column(name = "REFNATCLIENT")
    private BigDecimal refnatclient;

    @Column(name = "CODPROFILCLT")
    private String codprofilclt;

    @Column(name = "CODGEST")
    private String codgest;

    @Column(name = "CODUTIMOD")
    private String codutimod;

    @Column(name = "CODACT")
    private String codact;

    @Column(name = "CODCAT")
    private String codcat;

    @Column(name = "DTEINTCHR")
    private LocalDateTime dteintchr;

    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "CODPAYSNAT")
    private String codpaysnat;

    @Column(name = "IBU_CLIENT")
    private String ibuClient;

    @Column(name = "ADRESSE2")
    private String adresse2;

    @Column(name = "ADRESSE3")
    private String adresse3;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "CODGRPCLT")
    private String codgrpclt;

    @Column(name = "CODFAMCLT")
    private String codfamclt;

    @Column(name = "CODGUICHETCLT")
    private String codguichetclt;

    @Column(name = "ID_CONTREPARTY")
    private BigDecimal idContreparty;

    @Column(name = "STATUT")
    private String statut;

    @Column(name = "ID_INSTITUT")
    private BigDecimal idInstitut;

    @Column(name = "ID_GRADE")
    private BigDecimal idGrade;

    @Column(name = "DTECONTACT")
    private LocalDateTime dtecontact;

    @Column(name = "INTRODUCTEUR")
    private String introducteur;

    @Column(name = "ID_NIV_RISK_M")
    private BigDecimal idNivRiskM;

    @Column(name = "ID_NIV_RISK_C")
    private BigDecimal idNivRiskC;

    @Column(name = "AML_CHECK")
    private String amlCheck;

    @Column(name = "AML_RESULT")
    private String amlResult;

    @Column(name = "DTE_AML_CHECK")
    private LocalDateTime dteAmlCheck;
}
