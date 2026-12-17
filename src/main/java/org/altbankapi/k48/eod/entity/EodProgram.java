package org.altbankapi.k48.eod.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.eod.entity.id.EodProgramId;

/**
 * Maps table ALTBANK.PROG_FIN_JOURNEE (8 columns). PK: REFPROG, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "PROG_FIN_JOURNEE")
@Immutable
@IdClass(EodProgramId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EodProgram {

    @Id
    @Column(name = "REFPROG")
    private String refprog;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "LIBPROG")
    private String libprog;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "STARTED")
    private String started;

    @Column(name = "EXECUTED")
    private String executed;

    @Column(name = "BLOQUANT")
    private String bloquant;

    @Column(name = "DISABLED")
    private String disabled;
}
