package org.altbankapi.k48.cheque.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.cheque.entity.id.ChequeOppositionDetailId;

/**
 * Maps table ALTBANK.DETAIL_CHEQUE_OPPO (10 columns). PK: CODAGE, REFDETAIL.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "DETAIL_CHEQUE_OPPO")
@Immutable
@IdClass(ChequeOppositionDetailId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeOppositionDetail {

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

    @Column(name = "DEBUT_SERIE")
    private String debutSerie;

    @Column(name = "FIN_SERIE")
    private String finSerie;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "MONTCHQ")
    private BigDecimal montchq;
}
