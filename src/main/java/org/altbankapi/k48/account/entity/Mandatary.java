package org.altbankapi.k48.account.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.account.entity.id.MandataryId;

/**
 * Maps table ALTBANK.MANDATAIRES (35 columns). PK: CODAGE, CODMAND.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "MANDATAIRES")
@Immutable
@IdClass(MandataryId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Mandatary {

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "CODMAND")
    private BigDecimal codmand;

    @Column(name = "CODMUT")
    private String codmut;

    @Column(name = "DTENAISMAND")
    private LocalDateTime dtenaismand;

    @Column(name = "SEXE")
    private String sexe;

    @Column(name = "NOMJEUFILLE")
    private String nomjeufille;

    @Column(name = "CODREGMAT")
    private String codregmat;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "LIEUNAISMAND")
    private String lieunaismand;

    // TYPE TO CONFIRM: PHOTO_SIGNATURE has no text/number/date type in the inventory (mapped as binary).
    @Lob
    @Basic(fetch = FetchType.LAZY)
    @ToString.Exclude
    @Column(name = "PHOTO_SIGNATURE")
    private byte[] photoSignature;

    @Column(name = "DEPTNAISMAND")
    private String deptnaismand;

    @Column(name = "COMMNAISMAND")
    private String commnaismand;

    @Column(name = "PREDTENAISMAND")
    private String predtenaismand;

    @Column(name = "NOMPRENOMMAND")
    private String nomprenommand;

    @Column(name = "NUMPIECEMAND")
    private String numpiecemand;

    @Column(name = "DTEVALPIECEMAND")
    private LocalDateTime dtevalpiecemand;

    @Column(name = "LIEUDELIVPMAND")
    private String lieudelivpmand;

    @Column(name = "DTEDELIVPMAND")
    private LocalDateTime dtedelivpmand;

    @Column(name = "REFQLITE")
    private BigDecimal refqlite;

    @Column(name = "REFTITRE")
    private BigDecimal reftitre;

    @Column(name = "CODPID")
    private String codpid;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "ADRESSEMAND")
    private String adressemand;

    @Column(name = "CODEPOSTALMAND")
    private String codepostalmand;

    @Column(name = "CONTACTMAND")
    private String contactmand;

    @Column(name = "PHONE1MAND")
    private String phone1mand;

    @Column(name = "PHONE2MAND")
    private String phone2mand;

    @Column(name = "TELEXMAND")
    private String telexmand;

    @Column(name = "FAXMAND")
    private String faxmand;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODCLIENT")
    private String codclient;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;
}
