package org.altbankapi.k48.comex.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.comex.entity.id.DocumentaryCollectionId;

/**
 * Maps table ALTBANK.TBLREMDOC (50 columns). PK: REFRDOC, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBLREMDOC")
@Immutable
@IdClass(DocumentaryCollectionId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentaryCollection {

    @Id
    @Column(name = "REFRDOC")
    private String refrdoc;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "TYPERDOC")
    private String typerdoc;

    @Column(name = "ETATRDOC")
    private String etatrdoc;

    @Column(name = "CODDEVRDOC")
    private String coddevrdoc;

    @Column(name = "NOMEMETRECRDOC")
    private String nomemetrecrdoc;

    @Column(name = "ADREMETRECRDOC")
    private String adremetrecrdoc;

    @Column(name = "MONTRDOC")
    private BigDecimal montrdoc;

    @Column(name = "DTEVALRDOC")
    private LocalDateTime dtevalrdoc;

    @Column(name = "ETATREGRDOC")
    private String etatregrdoc;

    @Column(name = "MODREARDOC")
    private String modreardoc;

    @Column(name = "DESCPRODRDOC")
    private String descprodrdoc;

    @Column(name = "FRAISOUVRDOC")
    private String fraisouvrdoc;

    @Column(name = "DTEOUVRDOC")
    private LocalDateTime dteouvrdoc;

    @Column(name = "COMOUVRDOC")
    private BigDecimal comouvrdoc;

    @Column(name = "TAXEOUVRDOC")
    private BigDecimal taxeouvrdoc;

    @Column(name = "FRAISMODIFRDOC")
    private String fraismodifrdoc;

    @Column(name = "DTEMODIFRDOC")
    private LocalDateTime dtemodifrdoc;

    @Column(name = "CODUTIMODIFRDOC")
    private String codutimodifrdoc;

    @Column(name = "COMMODIFRDOC")
    private BigDecimal commodifrdoc;

    @Column(name = "TAXEMODIFRDOC")
    private BigDecimal taxemodifrdoc;

    @Column(name = "CODUTIOUVRDOC")
    private String codutiouvrdoc;

    @Column(name = "FRAISANNULRDOC")
    private String fraisannulrdoc;

    @Column(name = "DTEANNULRDOC")
    private LocalDateTime dteannulrdoc;

    @Column(name = "COMANNULRDOC")
    private BigDecimal comannulrdoc;

    @Column(name = "TAXEANNULRDOC")
    private BigDecimal taxeannulrdoc;

    @Column(name = "MOTIFANNULRDOC")
    private String motifannulrdoc;

    @Column(name = "CODUTIANNULRDOC")
    private String codutiannulrdoc;

    @Column(name = "INSTRUCRDOC")
    private String instrucrdoc;

    @Column(name = "DTECLORDOC")
    private LocalDateTime dteclordoc;

    @Column(name = "CODUTICLORDOC")
    private String coduticlordoc;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODBANKEME")
    private String codbankeme;

    @Column(name = "CODGUICHETBANKEME")
    private String codguichetbankeme;

    @Column(name = "CODBANKREC")
    private String codbankrec;

    @Column(name = "CODGUICHETBANKREC")
    private String codguichetbankrec;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "MONTCPTERDOC")
    private BigDecimal montcpterdoc;

    @Column(name = "REFEMETRECRDOC")
    private String refemetrecrdoc;

    @Column(name = "ETATOPE")
    private String etatope;

    @Column(name = "RESTREGLERRDOC")
    private BigDecimal restreglerrdoc;

    @Column(name = "CODDERO")
    private String coddero;

    @Column(name = "REFINTERREMDOC")
    private String refinterremdoc;

    @Column(name = "NOMORDNONCLT")
    private String nomordnonclt;

    @Column(name = "ADR1ORDNONCLT")
    private String adr1ordnonclt;

    @Column(name = "ADR2ORDNONCLT")
    private String adr2ordnonclt;

    @Column(name = "ADR3ORDNONCLT")
    private String adr3ordnonclt;

    @Column(name = "CODBANKNONCLT")
    private String codbanknonclt;

    @Column(name = "CODGUICHETNONCLT")
    private String codguichetnonclt;
}
