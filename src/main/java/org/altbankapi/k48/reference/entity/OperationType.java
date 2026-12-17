package org.altbankapi.k48.reference.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.TYPE_OPERATION (27 columns). PK: CODTYPEOPE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TYPE_OPERATION")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OperationType {

    @Id
    @Column(name = "CODTYPEOPE")
    private String codtypeope;

    @Column(name = "LIBTYPEOPE")
    private String libtypeope;

    @Column(name = "CODJN")
    private String codjn;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "GENERE_ECRITURES")
    private String genereEcritures;

    @Column(name = "NATURE_TYPEOPE")
    private String natureTypeope;

    @Column(name = "DELAI_ATT_ECRITURE")
    private BigDecimal delaiAttEcriture;

    @Column(name = "LIBECRIT")
    private String libecrit;

    @Column(name = "LIBECRITCOMM")
    private String libecritcomm;

    @Column(name = "POIDSSIGNOPE")
    private String poidssignope;

    @Column(name = "DECAPRENDRE")
    private String decaprendre;

    @Column(name = "CODDEVPLAFOND")
    private String coddevplafond;

    @Column(name = "MULTIVAL")
    private BigDecimal multival;

    @Column(name = "CTRLCPTEFRM")
    private BigDecimal ctrlcptefrm;

    @Column(name = "CODUTIMOD")
    private String codutimod;

    @Column(name = "CTRLPLAFOND")
    private BigDecimal ctrlplafond;

    @Column(name = "CTRLPROVISION")
    private BigDecimal ctrlprovision;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "CTRLCHAPAUTO")
    private BigDecimal ctrlchapauto;

    @Column(name = "DEROGEABLE")
    private BigDecimal derogeable;

    @Column(name = "CTRLOPPO")
    private BigDecimal ctrloppo;

    @Column(name = "MONTPLAFOND")
    private BigDecimal montplafond;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "TO_CHECK_AML")
    private String toCheckAml;

    @Column(name = "CBL_IS_CACH")
    private String cblIsCach;

    @Column(name = "INCIDENT_PAIEMENT")
    private String incidentPaiement;
}
