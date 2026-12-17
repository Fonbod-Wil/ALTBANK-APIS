package org.altbankapi.k48.guarantee.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.guarantee.entity.id.GuaranteeTypeId;

/**
 * Maps table ALTBANK.TYPE_GARANTI (7 columns). PK: CODTYPE_GAR, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TYPE_GARANTI")
@Immutable
@IdClass(GuaranteeTypeId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeType {

    @Id
    @Column(name = "CODTYPE_GAR")
    private String codtypeGar;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "LIBELE")
    private String libele;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODTYPEDOS")
    private String codtypedos;
}
