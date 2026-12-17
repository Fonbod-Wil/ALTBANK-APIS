package org.altbankapi.k48.comex.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.comex.entity.id.FreeBillSettlementId;

/**
 * Maps table ALTBANK.TBLECHREGEFFETLIBRE (22 columns). PK: REFREGEFF, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBLECHREGEFFETLIBRE")
@Immutable
@IdClass(FreeBillSettlementId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FreeBillSettlement {

    @Id
    @Column(name = "REFREGEFF")
    private String refregeff;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "REFEFF")
    private String refeff;

    @Column(name = "BNKREGEFF")
    private String bnkregeff;

    @Column(name = "MODREGEFF")
    private String modregeff;

    @Column(name = "MONTREGEFF")
    private BigDecimal montregeff;

    @Column(name = "MONTREGCPTEEFF")
    private BigDecimal montregcpteeff;

    @Column(name = "MOTIFREGEFF")
    private String motifregeff;

    @Column(name = "CODMOTIFREGEFF")
    private String codmotifregeff;

    @Column(name = "ETATREGECHEFF")
    private String etatregecheff;

    @Column(name = "ETATPAIEECHEFF")
    private String etatpaieecheff;

    @Column(name = "DTEPAIEEFF")
    private LocalDateTime dtepaieeff;

    @Column(name = "DTEPREVREGEFF")
    private LocalDateTime dteprevregeff;

    @Column(name = "FRAISREGCLIEFF")
    private String fraisregclieff;

    @Column(name = "COMREGEFF")
    private BigDecimal comregeff;

    @Column(name = "TAXEREGEFF")
    private BigDecimal taxeregeff;

    @Column(name = "UTILREGEFF")
    private String utilregeff;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "GUICHETBNKREGEFF")
    private String guichetbnkregeff;

    @Column(name = "NUMEFF")
    private String numeff;

    @Column(name = "COMIMPAYECORRESP")
    private BigDecimal comimpayecorresp;

    @Column(name = "ETATOPE")
    private String etatope;
}
