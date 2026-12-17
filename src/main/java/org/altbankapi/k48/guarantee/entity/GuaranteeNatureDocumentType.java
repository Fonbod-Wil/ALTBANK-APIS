package org.altbankapi.k48.guarantee.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.guarantee.entity.id.GuaranteeNatureDocumentTypeId;

/**
 * Maps table ALTBANK.NATGARANTI_TYPEDOCUMENT (9 columns). PK: CODNATGAR, CODTYPEDOC.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "NATGARANTI_TYPEDOCUMENT")
@Immutable
@IdClass(GuaranteeNatureDocumentTypeId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeNatureDocumentType {

    @Id
    @Column(name = "CODNATGAR")
    private String codnatgar;

    @Id
    @Column(name = "CODTYPEDOC")
    private String codtypedoc;

    @Column(name = "OBLIGATOIRE")
    private String obligatoire;

    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;
}
