package org.altbankapi.k48.compensation.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.CPENS_NATURE_CHEQUE (7 columns). PK: CODNATCHQ.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "CPENS_NATURE_CHEQUE")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompensationChequeNature {

    @Id
    @Column(name = "CODNATCHQ")
    private String codnatchq;

    @Column(name = "LIBELLE")
    private String libelle;

    @Column(name = "CODUTI_CREA")
    private String codutiCrea;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "CODUTI_MOD")
    private String codutiMod;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;
}
