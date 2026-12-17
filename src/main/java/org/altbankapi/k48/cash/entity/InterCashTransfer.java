package org.altbankapi.k48.cash.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.cash.entity.id.InterCashTransferId;

/**
 * Maps table ALTBANK.TRANS_INTERCAISSE (24 columns). PK: REF_TRANS, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TRANS_INTERCAISSE")
@Immutable
@IdClass(InterCashTransferId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InterCashTransfer {

    @Id
    @Column(name = "REF_TRANS")
    private String refTrans;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "MONTANT")
    private BigDecimal montant;

    @Column(name = "MODTRANS")
    private String modtrans;

    @Column(name = "ETATTRANS")
    private String etattrans;

    @Column(name = "DTECOMPI")
    private LocalDateTime dtecompi;

    @Column(name = "DTECOMPS")
    private LocalDateTime dtecomps;

    @Column(name = "REFPIECE")
    private String refpiece;

    @Column(name = "CODOPEI")
    private String codopei;

    @Column(name = "CODOPES")
    private String codopes;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODCAIS_S")
    private String codcaisS;

    @Column(name = "CODCAIS_C")
    private String codcaisC;

    @Column(name = "ORGFONDS")
    private String orgfonds;

    @Column(name = "CODAGE_O")
    private String codageO;

    @Column(name = "CODAGE_D")
    private String codageD;

    @Column(name = "CODBANK_O")
    private String codbankO;

    @Column(name = "CODBANK_D")
    private String codbankD;

    @Column(name = "CODGUICHET_O")
    private String codguichetO;

    @Column(name = "CODGUICHET_D")
    private String codguichetD;

    @Column(name = "NUMCPTE_S")
    private String numcpteS;

    @Column(name = "NUMCPTE_C")
    private String numcpteC;

    @Column(name = "ETATOPE")
    private String etatope;

    @Column(name = "NUMCPTE_MVT")
    private String numcpteMvt;
}
