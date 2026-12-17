package org.altbankapi.k48.guarantee.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.guarantee.entity.id.GuaranteeDocumentId;

/**
 * Maps table ALTBANK.GARANTIE_DOCUMENT (8 columns). PK: NUMGAR, CODAGE, CODDOC.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "GARANTIE_DOCUMENT")
@Immutable
@IdClass(GuaranteeDocumentId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeDocument {

    @Id
    @Column(name = "NUMGAR")
    private String numgar;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "CODDOC")
    private String coddoc;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;
}
