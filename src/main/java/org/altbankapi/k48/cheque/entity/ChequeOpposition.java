package org.altbankapi.k48.cheque.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.cheque.entity.id.ChequeOppositionId;

/**
 * Maps table ALTBANK.CHEQUE_OPPO (12 columns). PK: CODAGE, REFDETAIL.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "CHEQUE_OPPO")
@Immutable
@IdClass(ChequeOppositionId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeOpposition {

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "REFDETAIL")
    private String refdetail;

    @Column(name = "NUMBORD")
    private String numbord;

    @Column(name = "REFCHR")
    private String refchr;

    @Column(name = "NUMCHQ")
    private String numchq;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODBNK")
    private String codbnk;

    @Column(name = "CHE_CODAGE")
    private String cheCodage;

    @Column(name = "MONTCHQ")
    private BigDecimal montchq;

    @Column(name = "CODTYPEOPPO")
    private String codtypeoppo;
}
