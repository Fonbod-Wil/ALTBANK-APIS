package org.altbankapi.k48.reference.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.AGENCE (44 columns). PK: CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "AGENCE")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Branch {

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "NOMAGE")
    private String nomage;

    @Column(name = "ADRAGE")
    private String adrage;

    @Column(name = "TELAGE")
    private String telage;

    @Column(name = "FAXAGE")
    private String faxage;

    @Column(name = "MAILAGE")
    private String mailage;

    @Column(name = "LOCAGE")
    private String locage;

    @Column(name = "TELEXAGE")
    private String telexage;

    @Column(name = "CODBNK")
    private String codbnk;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTECREAGE")
    private LocalDateTime dtecreage;

    @Column(name = "ETATAGE")
    private String etatage;

    @Column(name = "DTECOMPAGE")
    private LocalDateTime dtecompage;

    @Column(name = "DTE_DEBUT_EXO")
    private LocalDateTime dteDebutExo;

    @Column(name = "DTE_FIN_EXO")
    private LocalDateTime dteFinExo;

    @Column(name = "SURHORSPLACEAGE")
    private String surhorsplaceage;

    @Column(name = "COMPENS_CENTRALISE")
    private String compensCentralise;

    @Column(name = "CODAGE_CENTCOMP")
    private String codageCentcomp;

    @Column(name = "TYPEAGE")
    private String typeage;

    @Column(name = "DATECOMPENATION")
    private LocalDateTime datecompenation;

    @Column(name = "ETATCOMPENS")
    private String etatcompens;

    @Column(name = "DTE_PRE_COMPENSATION")
    private LocalDateTime dtePreCompensation;

    @Column(name = "CODGUICHET")
    private String codguichet;

    @Column(name = "NBRJENCCHQ")
    private BigDecimal nbrjencchq;

    @Column(name = "NBRJENCEFF")
    private BigDecimal nbrjenceff;

    @Column(name = "NBRJRECOUB")
    private BigDecimal nbrjrecoub;

    @Column(name = "NBRJ")
    private BigDecimal nbrj;

    @Column(name = "NUMEXO")
    private String numexo;

    @Column(name = "AGEGBDE")
    private String agegbde;

    @Column(name = "LUNFERIE")
    private String lunferie;

    @Column(name = "MARFERIE")
    private String marferie;

    @Column(name = "MERFERIE")
    private String merferie;

    @Column(name = "JEUFERIE")
    private String jeuferie;

    @Column(name = "VENFERIE")
    private String venferie;

    @Column(name = "SAMFERIE")
    private String samferie;

    @Column(name = "DIMFERIE")
    private String dimferie;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "CODPLACE")
    private String codplace;

    @Column(name = "ID_NATAGE")
    private BigDecimal idNatage;

    @Column(name = "ID_COUNTY")
    private BigDecimal idCounty;

    @Column(name = "COUNTY_CODE")
    private String countyCode;

    @Column(name = "CODCLTRESP")
    private String codcltresp;
}
