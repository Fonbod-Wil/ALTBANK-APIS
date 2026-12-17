package org.altbankapi.k48.comex.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.comex.entity.id.FreeBillId;

/**
 * Maps table ALTBANK.TBLEFFETLIBRE (56 columns). PK: REFEFF, CODAGE, NUMEFF.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBLEFFETLIBRE")
@Immutable
@IdClass(FreeBillId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FreeBill {

    @Id
    @Column(name = "REFEFF")
    private String refeff;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Id
    @Column(name = "NUMEFF")
    private String numeff;

    @Column(name = "CODDEVEFF")
    private String coddeveff;

    @Column(name = "TYPEEFF")
    private String typeeff;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "NOMREMCLIEFF")
    private String nomremclieff;

    @Column(name = "ADRREMCLIEFF")
    private String adrremclieff;

    @Column(name = "REFREMCLIEFF")
    private String refremclieff;

    @Column(name = "NUMCPTEREMCLIEFF")
    private String numcpteremclieff;

    @Column(name = "BNKREMCLIEFF")
    private String bnkremclieff;

    @Column(name = "GUICHETBNKREMCLIEFF")
    private String guichetbnkremclieff;

    @Column(name = "MODEMISEFF")
    private String modemiseff;

    @Column(name = "NATOPERATEFF")
    private String natoperateff;

    @Column(name = "MONTEFF")
    private BigDecimal monteff;

    @Column(name = "MONTCPTEEFF")
    private BigDecimal montcpteeff;

    @Column(name = "RESTREGLEREFF")
    private BigDecimal restreglereff;

    @Column(name = "RETGARANTEFF")
    private String retgaranteff;

    @Column(name = "DTEEXPEFF")
    private LocalDateTime dteexpeff;

    @Column(name = "LIEUEXPEFF")
    private String lieuexpeff;

    @Column(name = "LIEUDESTEFF")
    private String lieudesteff;

    @Column(name = "DTEECHEFF")
    private LocalDateTime dteecheff;

    @Column(name = "MODREAEFF")
    private String modreaeff;

    @Column(name = "ETATEFF")
    private String etateff;

    @Column(name = "ETATREGEFF")
    private String etatregeff;

    @Column(name = "NATEFF")
    private String nateff;

    @Column(name = "EFFACCEPTE")
    private String effaccepte;

    @Column(name = "MOTIFACCEPEFF")
    private String motifaccepeff;

    @Column(name = "DTEACCEPEFF")
    private LocalDateTime dteaccepeff;

    @Column(name = "FRAISOUVEFF")
    private String fraisouveff;

    @Column(name = "COMOUVEFF")
    private BigDecimal comouveff;

    @Column(name = "TAXEOUVEFF")
    private BigDecimal taxeouveff;

    @Column(name = "DTEOUVEFF")
    private LocalDateTime dteouveff;

    @Column(name = "UTILOUVEFF")
    private String utilouveff;

    @Column(name = "DTEMODIFEFF")
    private LocalDateTime dtemodifeff;

    @Column(name = "FRAISMODIFEFF")
    private String fraismodifeff;

    @Column(name = "COMMODIFEFF")
    private BigDecimal commodifeff;

    @Column(name = "TAXEMODIFEFF")
    private BigDecimal taxemodifeff;

    @Column(name = "UTILMODIFEFF")
    private String utilmodifeff;

    @Column(name = "DTEANNULEFF")
    private LocalDateTime dteannuleff;

    @Column(name = "FRAISANNULEFF")
    private String fraisannuleff;

    @Column(name = "COMANNULEFF")
    private BigDecimal comannuleff;

    @Column(name = "TAXEANNULEFF")
    private BigDecimal taxeannuleff;

    @Column(name = "UTILANNULEFF")
    private String utilannuleff;

    @Column(name = "MOTIFANNULEFF")
    private String motifannuleff;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "BNKCORRESPEFF")
    private String bnkcorrespeff;

    @Column(name = "GUICHETBNKCORRESPEFF")
    private String guichetbnkcorrespeff;

    @Column(name = "UTILACCEPEFF")
    private String utilaccepeff;

    @Column(name = "DTECLOEFF")
    private LocalDateTime dtecloeff;

    @Column(name = "UTILCLOEFF")
    private String utilcloeff;

    @Column(name = "MONTOTALEFF")
    private BigDecimal montotaleff;

    @Column(name = "MONTOTALCPTEEFF")
    private BigDecimal montotalcpteeff;

    @Column(name = "MONTRESTDOSSIER")
    private BigDecimal montrestdossier;

    @Column(name = "ETATOPE")
    private String etatope;
}
