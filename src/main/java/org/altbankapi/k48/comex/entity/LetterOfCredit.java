package org.altbankapi.k48.comex.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.comex.entity.id.LetterOfCreditId;

/**
 * Maps table ALTBANK.TBLCREDOC (62 columns). PK: REFCDOC, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBLCREDOC")
@Immutable
@IdClass(LetterOfCreditId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LetterOfCredit {

    @Id
    @Column(name = "REFCDOC")
    private String refcdoc;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "CODDEVCDOC")
    private String coddevcdoc;

    @Column(name = "TYPECDOC")
    private String typecdoc;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "NOMCLIBENCDOC")
    private String nomclibencdoc;

    @Column(name = "ADRCLIBENCDOC")
    private String adrclibencdoc;

    @Column(name = "REFCLIBENCDOC")
    private String refclibencdoc;

    @Column(name = "NUMCPTECLIBENCDOC")
    private String numcpteclibencdoc;

    @Column(name = "BNKCLIBENCDOC")
    private String bnkclibencdoc;

    @Column(name = "GUICHETBNKCLIBENCDOC")
    private String guichetbnkclibencdoc;

    @Column(name = "BNKNOTIFEMETCDOC")
    private String bnknotifemetcdoc;

    @Column(name = "GUICHETBNKNOTIFEMETCDOC")
    private String guichetbnknotifemetcdoc;

    @Column(name = "BNKCONFIRMCDOC")
    private String bnkconfirmcdoc;

    @Column(name = "GUICHETBNKCONFIRMCDOC")
    private String guichetbnkconfirmcdoc;

    @Column(name = "REFLETCREDCDOC")
    private String refletcredcdoc;

    @Column(name = "MODENVLETCREDCDOC")
    private String modenvletcredcdoc;

    @Column(name = "CREDCONFIRMCDOC")
    private String credconfirmcdoc;

    @Column(name = "CREDREVOCDOC")
    private String credrevocdoc;

    @Column(name = "MONTCDOC")
    private BigDecimal montcdoc;

    @Column(name = "MONTCPTECDOC")
    private BigDecimal montcptecdoc;

    @Column(name = "RESTREGLERCDOC")
    private BigDecimal restreglercdoc;

    @Column(name = "RETGARANTCDOC")
    private String retgarantcdoc;

    @Column(name = "MODREACDOC")
    private String modreacdoc;

    @Column(name = "DTEVALIDCDOC")
    private LocalDateTime dtevalidcdoc;

    @Column(name = "LIEUVALIDCDOC")
    private String lieuvalidcdoc;

    @Column(name = "DTEPRISECPTECDOC")
    private LocalDateTime dteprisecptecdoc;

    @Column(name = "ETATCDOC")
    private String etatcdoc;

    @Column(name = "ETATREGCDOC")
    private String etatregcdoc;

    @Column(name = "DESCPRODCDOC")
    private String descprodcdoc;

    @Column(name = "DELAIPRESDOCS")
    private BigDecimal delaipresdocs;

    @Column(name = "INSTRUCCDOC")
    private String instruccdoc;

    @Column(name = "EXPPARTCDOC")
    private String exppartcdoc;

    @Column(name = "MODEXPCDOC")
    private String modexpcdoc;

    @Column(name = "LIEUEXPCDOC")
    private String lieuexpcdoc;

    @Column(name = "DTELIMITEXPCDOC")
    private LocalDateTime dtelimitexpcdoc;

    @Column(name = "DESTPRODCDOC")
    private String destprodcdoc;

    @Column(name = "TRANSBORDCDOC")
    private String transbordcdoc;

    @Column(name = "COMOUVCDOC")
    private BigDecimal comouvcdoc;

    @Column(name = "TAXEOUVCDOC")
    private BigDecimal taxeouvcdoc;

    @Column(name = "DTEOUVCDOC")
    private LocalDateTime dteouvcdoc;

    @Column(name = "UTILOUVCDOC")
    private String utilouvcdoc;

    @Column(name = "DTEMODIFCDOC")
    private LocalDateTime dtemodifcdoc;

    @Column(name = "FRAISMODIFCDOC")
    private String fraismodifcdoc;

    @Column(name = "COMMODIFCDOC")
    private BigDecimal commodifcdoc;

    @Column(name = "TAXEMODIFCDOC")
    private BigDecimal taxemodifcdoc;

    @Column(name = "UTILMODIFCDOC")
    private String utilmodifcdoc;

    @Column(name = "DTEANNULCDOC")
    private LocalDateTime dteannulcdoc;

    @Column(name = "FRAISANNULCDOC")
    private String fraisannulcdoc;

    @Column(name = "COMANNULCDOC")
    private BigDecimal comannulcdoc;

    @Column(name = "TAXEANNULCDOC")
    private BigDecimal taxeannulcdoc;

    @Column(name = "UTILANNULCDOC")
    private String utilannulcdoc;

    @Column(name = "MOTIFANNULCDOC")
    private String motifannulcdoc;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "DTECLOCDOC")
    private LocalDateTime dteclocdoc;

    @Column(name = "MONTPROVCPTECDOC")
    private BigDecimal montprovcptecdoc;

    @Column(name = "RESTMONTPROVCPTECDOC")
    private BigDecimal restmontprovcptecdoc;

    @Column(name = "TAUX_PROVISION")
    private BigDecimal tauxProvision;

    @Column(name = "PROVISION")
    private String provision;

    @Column(name = "ETATOPE")
    private String etatope;

    @Column(name = "CODDERO")
    private String coddero;
}
