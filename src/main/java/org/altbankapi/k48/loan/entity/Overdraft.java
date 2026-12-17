package org.altbankapi.k48.loan.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.loan.entity.id.OverdraftId;

/**
 * Maps table ALTBANK.DECOUVERT (38 columns). PK: REFDEC, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "DECOUVERT")
@Immutable
@IdClass(OverdraftId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Overdraft {

    @Id
    @Column(name = "REFDEC")
    private String refdec;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "MONTANT")
    private BigDecimal montant;

    @Column(name = "DTEDEC")
    private LocalDateTime dtedec;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "MOTIFDEC")
    private String motifdec;

    @Column(name = "ETATDEC")
    private String etatdec;

    @Column(name = "DTELEV")
    private LocalDateTime dtelev;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "CODUTILEV")
    private String codutilev;

    @Column(name = "DTEDEBDEC")
    private LocalDateTime dtedebdec;

    @Column(name = "DTEFINDEC")
    private LocalDateTime dtefindec;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "COMDEC")
    private BigDecimal comdec;

    @Column(name = "TAXEDEC")
    private BigDecimal taxedec;

    @Column(name = "TAUX_DVERT")
    private BigDecimal tauxDvert;

    @Column(name = "CODTYPECRED")
    private String codtypecred;

    @Column(name = "CODACT")
    private String codact;

    @Column(name = "POIDS_SGN_REQUIS")
    private String poidsSgnRequis;

    @Column(name = "CUMUL_PROV")
    private BigDecimal cumulProv;

    @Column(name = "DTEDERCALPROV")
    private LocalDateTime dtedercalprov;

    @Column(name = "PROV_EXTOURNE")
    private String provExtourne;

    @Column(name = "CODCLASS")
    private String codclass;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "DOSSIER_COMPLET")
    private String dossierComplet;

    @Column(name = "DTEFINPREC")
    private LocalDateTime dtefinprec;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "EXT_DEC")
    private String extDec;

    @Column(name = "MONT_DECUTI")
    private BigDecimal montDecuti;

    @Column(name = "NUMCPTE_DEC")
    private String numcpteDec;

    @Column(name = "TEG")
    private BigDecimal teg;

    @Column(name = "ID_COUNTERPART")
    private BigDecimal idCounterpart;

    @Column(name = "RISK_WEIGHT")
    private BigDecimal riskWeight;

    @Column(name = "ID_GRADE")
    private BigDecimal idGrade;

    @Column(name = "ID_INSTITUT")
    private BigDecimal idInstitut;

    @Column(name = "CODNATENG")
    private String codnateng;

    @Column(name = "ID_NATENG")
    private BigDecimal idNateng;
}
