package org.altbankapi.k48.comex.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.comex.entity.id.LcExpectedDocumentId;

/**
 * Maps table ALTBANK.TBLDOCATTCREDOC (13 columns). PK: CODTYPEDOC, REFCDOC, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBLDOCATTCREDOC")
@Immutable
@IdClass(LcExpectedDocumentId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LcExpectedDocument {

    @Id
    @Column(name = "CODTYPEDOC")
    private String codtypedoc;

    @Id
    @Column(name = "REFCDOC")
    private String refcdoc;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "TYPEDOC")
    private String typedoc;

    @Column(name = "NBREXPTOT")
    private BigDecimal nbrexptot;

    @Column(name = "OBLIGATOIRE")
    private String obligatoire;

    @Column(name = "NUMCOUR")
    private String numcour;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "NBREEXPRECU")
    private BigDecimal nbreexprecu;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "CODUTIMOD")
    private String codutimod;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;
}
