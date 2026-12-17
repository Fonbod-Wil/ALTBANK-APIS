package org.altbankapi.k48.cheque.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.MOTIF_OPPOSITION (2 columns). PK: CODMOTIFOPP.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "MOTIF_OPPOSITION")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OppositionReason {

    @Id
    @Column(name = "CODMOTIFOPP")
    private String codmotifopp;

    @Column(name = "INTITULE_MOTIFOPP")
    private String intituleMotifopp;
}
