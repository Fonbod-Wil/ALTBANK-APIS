package org.altbankapi.k48.customer.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.BK_ACTIONNAIRE (31 columns). PK: REFACTIONNAIRE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "BK_ACTIONNAIRE")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Shareholder {

    @Id
    @Column(name = "REFACTIONNAIRE")
    private String refactionnaire;

    @Column(name = "NOM")
    private String nom;

    @Column(name = "CODPAYS")
    private String codpays;

    @Column(name = "ADRESSE")
    private String adresse;

    @Column(name = "CODBANK")
    private String codbank;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "NBREPART")
    private BigDecimal nbrepart;

    @Column(name = "VALEURPART")
    private BigDecimal valeurpart;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODUTIMOD")
    private String codutimod;

    @Column(name = "CODPAYS_RES")
    private String codpaysRes;

    @Column(name = "CODCLIENT")
    private String codclient;

    @Column(name = "ID_TYPE_OWNERSHIP")
    private BigDecimal idTypeOwnership;

    @Column(name = "ID_TYPE_SHARE")
    private BigDecimal idTypeShare;

    @Column(name = "DATE_OF_BIRTH")
    private LocalDateTime dateOfBirth;

    @Column(name = "PLACE_OF_BIRTH")
    private String placeOfBirth;

    @Column(name = "BUSINESS_TIN")
    private String businessTin;

    @Column(name = "SHARE_CERT_NO")
    private String shareCertNo;

    @Column(name = "ID_NAT_ACT")
    private BigDecimal idNatAct;

    @Column(name = "POURCENT_SOUSCRIPT")
    private BigDecimal pourcentSouscript;

    @Column(name = "MNT_LIBERE")
    private BigDecimal mntLibere;

    @Column(name = "ID_TYPEPERS")
    private BigDecimal idTypepers;

    @Column(name = "TYPE_PERS")
    private String typePers;

    @Column(name = "MEMBRE_CONSEIL")
    private String membreConseil;

    @Column(name = "MONT_SOUSCRIPT")
    private BigDecimal montSouscript;

    @Column(name = "FONCTION")
    private String fonction;

    @Column(name = "APPOINTMENT_DTE")
    private LocalDateTime appointmentDte;

    @Column(name = "PERSONNE_REPRESENTE")
    private String personneRepresente;
}
