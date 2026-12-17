package org.altbankapi.k48.comex.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.comex.entity.id.LcReceivedDocumentId;

/**
 * Maps table ALTBANK.TBLDOCRECUCREDOC (16 columns). PK: CODTYPEDOC, REFCDOC, CODAGE, DTERECEP.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBLDOCRECUCREDOC")
@Immutable
@IdClass(LcReceivedDocumentId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LcReceivedDocument {

    @Id
    @Column(name = "CODTYPEDOC")
    private String codtypedoc;

    @Id
    @Column(name = "REFCDOC")
    private String refcdoc;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "DTERECEP")
    private LocalDateTime dterecep;

    @Column(name = "TYPEDOC")
    private String typedoc;

    @Column(name = "NBREXPRECU")
    private BigDecimal nbrexprecu;

    @Column(name = "NBREXPTOT")
    private BigDecimal nbrexptot;

    @Column(name = "OBLIGATOIRE")
    private String obligatoire;

    @Column(name = "CONFORME")
    private String conforme;

    @Column(name = "RESERVE")
    private String reserve;

    @Column(name = "NUMCOUR")
    private String numcour;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "CODUTIMOD")
    private String codutimod;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;
}
