package org.altbankapi.k48.cheque.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.TYPE_CHEQUIER (10 columns). PK: REFTCHR.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TYPE_CHEQUIER")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeBookType {

    @Id
    @Column(name = "REFTCHR")
    private String reftchr;

    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "INTITULE")
    private String intitule;

    @Column(name = "NBRCHQCHR")
    private BigDecimal nbrchqchr;

    @Column(name = "FRAISDEMCHR")
    private BigDecimal fraisdemchr;

    @Column(name = "FRAISREMCHR")
    private BigDecimal fraisremchr;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODDEV")
    private String coddev;
}
