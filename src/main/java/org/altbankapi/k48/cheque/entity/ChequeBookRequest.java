package org.altbankapi.k48.cheque.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.cheque.entity.id.ChequeBookRequestId;

/**
 * Maps table ALTBANK.DEMANDE_CHEQUIER (18 columns). PK: NUMDEMANDE, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "DEMANDE_CHEQUIER")
@Immutable
@IdClass(ChequeBookRequestId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeBookRequest {

    @Id
    @Column(name = "NUMDEMANDE")
    private String numdemande;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "MODEMISDISPO")
    private String modemisdispo;

    @Column(name = "COMMISSION")
    private BigDecimal commission;

    @Column(name = "TAXE")
    private BigDecimal taxe;

    @Column(name = "ADRESSE1")
    private String adresse1;

    @Column(name = "ADRESSE2")
    private String adresse2;

    @Column(name = "ADRESSE3")
    private String adresse3;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "DTEDEMANDE")
    private LocalDateTime dtedemande;

    @Column(name = "ETATDEM")
    private String etatdem;

    @Column(name = "CODUTI_ANN")
    private String codutiAnn;

    @Column(name = "DTEANNUL")
    private LocalDateTime dteannul;

    @Column(name = "CODUTIMOD")
    private String codutimod;
}
