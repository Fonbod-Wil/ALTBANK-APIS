package org.altbankapi.k48.customer.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.PERSONNE (52 columns). PK: CODPERS.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "PERSONNE")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Person {

    @Id
    @Column(name = "CODPERS")
    private BigDecimal codpers;

    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "CODMUT")
    private String codmut;

    @Column(name = "DTENAIS")
    private LocalDateTime dtenais;

    @Column(name = "SEXE")
    private String sexe;

    @Column(name = "EMPMUT")
    private String empmut;

    @Column(name = "NBREEPOUSE")
    private BigDecimal nbreepouse;

    @Column(name = "NBREENFANT")
    private BigDecimal nbreenfant;

    @Column(name = "NOMJEUFILLE")
    private String nomjeufille;

    @Column(name = "NOMCONJ")
    private String nomconj;

    @Column(name = "DTENAISCONJ")
    private LocalDateTime dtenaisconj;

    @Column(name = "LIEUNAISCONJ")
    private String lieunaisconj;

    @Column(name = "CODREGMAT")
    private String codregmat;

    @Column(name = "CODPROF")
    private String codprof;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODPAYS_ORG")
    private String codpaysOrg;

    @Column(name = "LIEUNAIS")
    private String lieunais;

    @Column(name = "DEPTNAISPER")
    private String deptnaisper;

    @Column(name = "COMMNAISPER")
    private String commnaisper;

    @Column(name = "PREDTENAISPER")
    private String predtenaisper;

    @Column(name = "PRENOMPER")
    private String prenomper;

    @Column(name = "NOMPER")
    private String nomper;

    @Column(name = "CODTRANREV")
    private String codtranrev;

    @Column(name = "SITUATIONFAMPER")
    private String situationfamper;

    @Column(name = "NUMPIECECLT")
    private String numpiececlt;

    @Column(name = "DTEVALPIECECLT")
    private LocalDateTime dtevalpiececlt;

    @Column(name = "LIEUDELIVPCLT")
    private String lieudelivpclt;

    @Column(name = "DTEDELIVPCLT")
    private LocalDateTime dtedelivpclt;

    @Column(name = "REFQLITE")
    private BigDecimal refqlite;

    @Column(name = "REFTITRE")
    private BigDecimal reftitre;

    @Column(name = "CODPID")
    private String codpid;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODPROF_SEC")
    private String codprofSec;

    @Column(name = "ISSUING_AUTORITY_ID")
    private String issuingAutorityId;

    @Column(name = "NOMPERE")
    private String nompere;

    @Column(name = "PRENOMPERE")
    private String prenompere;

    @Column(name = "NOMNAISMERE")
    private String nomnaismere;

    @Column(name = "PRMMRE")
    private String prmmre;

    @Column(name = "CODPAYSNAIS")
    private String codpaysnais;

    @Column(name = "NUMSECSOC")
    private String numsecsoc;

    @Column(name = "STUELLE")
    private String stuelle;

    @Column(name = "STATUTCLT")
    private String statutclt;

    @Column(name = "SITBANCAIRE")
    private String sitbancaire;

    @Column(name = "DTEDEBIB")
    private LocalDateTime dtedebib;

    @Column(name = "DTEFINIB")
    private LocalDateTime dtefinib;

    @Column(name = "CODPAYSEMIPID")
    private String codpaysemipid;

    @Column(name = "RESIDENT")
    private String resident;

    @Column(name = "DEPENSEMENS")
    private BigDecimal depensemens;

    @Column(name = "PROPRITAIRE")
    private String propritaire;

    @Column(name = "DTE_EMB")
    private LocalDateTime dteEmb;

    @Column(name = "ADRESSE_EMP")
    private String adresseEmp;
}
