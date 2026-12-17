package org.altbankapi.k48.cheque.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.cheque.entity.id.ChequeId;

/**
 * Maps table ALTBANK.CHEQUE (36 columns). PK: NUMCHQ, CODBNK.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "CHEQUE")
@Immutable
@IdClass(ChequeId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cheque {

    @Id
    @Column(name = "NUMCHQ")
    private String numchq;

    @Id
    @Column(name = "CODBNK")
    private String codbnk;

    @Column(name = "MONTCHQ")
    private BigDecimal montchq;

    @Column(name = "SITUATIONCHQ")
    private String situationchq;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "NUMCPTECHQ")
    private String numcptechq;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "TYPE_CHEQUE")
    private String typeCheque;

    @Column(name = "EMETTEUR")
    private String emetteur;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODMOTIF")
    private String codmotif;

    @Column(name = "DTESITUATION")
    private LocalDateTime dtesituation;

    @Column(name = "REFCHR")
    private String refchr;

    @Column(name = "SITCHQAVANTOPP")
    private String sitchqavantopp;

    @Column(name = "NATCHQ")
    private String natchq;

    @Column(name = "NOMPORTEURCHQ")
    private String nomporteurchq;

    @Column(name = "ADRPORTEURCHQ")
    private String adrporteurchq;

    @Column(name = "NUMPIDPORTEURCHQ")
    private String numpidporteurchq;

    @Column(name = "DTEDELPIDPORCHQ")
    private LocalDateTime dtedelpidporchq;

    @Column(name = "LIEUDELPIDPORCHQ")
    private String lieudelpidporchq;

    @Column(name = "CODPID")
    private String codpid;

    @Column(name = "BENEFICIAIRECHQ")
    private String beneficiairechq;

    @Column(name = "NUMCERTCHQBNK")
    private String numcertchqbnk;

    @Column(name = "NUMBORCERTCHQ")
    private String numborcertchq;

    @Column(name = "NUMEMCHQBANK")
    private String numemchqbank;

    @Column(name = "MOTIF")
    private String motif;

    @Column(name = "DTECERTIF")
    private LocalDateTime dtecertif;

    @Column(name = "DTEANNCERT")
    private LocalDateTime dteanncert;

    @Column(name = "COMMISSIONCERTCHQ")
    private BigDecimal commissioncertchq;

    @Column(name = "TAXECERTCHQ")
    private BigDecimal taxecertchq;

    @Column(name = "CODTYPEOPPO")
    private String codtypeoppo;

    @Column(name = "NUMCPTE_EMCHQ")
    private String numcpteEmchq;

    @Column(name = "CODDEV_EMCHQ")
    private String coddevEmchq;

    @Column(name = "MONTDEVCPTE")
    private BigDecimal montdevcpte;
}
