package org.altbankapi.k48.account.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.account.entity.id.FundReservationId;

/**
 * Maps table ALTBANK.RESERVATION_FOND (19 columns). PK: REF_RESERVATION, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "RESERVATION_FOND")
@Immutable
@IdClass(FundReservationId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FundReservation {

    @Id
    @Column(name = "REF_RESERVATION")
    private String refReservation;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "MONTANT_RESERVE")
    private BigDecimal montantReserve;

    @Column(name = "CODUTI_LEVEE")
    private String codutiLevee;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "DATE_RESERVATION")
    private LocalDateTime dateReservation;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "MOTIF")
    private String motif;

    @Column(name = "ETAT_RESERVATION")
    private String etatReservation;

    @Column(name = "DATE_LEVEE")
    private LocalDateTime dateLevee;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODCLIENT")
    private String codclient;

    @Column(name = "COMMISSION")
    private BigDecimal commission;

    @Column(name = "TAXE")
    private BigDecimal taxe;

    @Column(name = "CODTYPEOPE")
    private String codtypeope;

    @Column(name = "POIDS_SGN_REQUIS")
    private String poidsSgnRequis;

    @Column(name = "TRANS_ID")
    private BigDecimal transId;

    @Column(name = "REF_EBK")
    private String refEbk;
}
