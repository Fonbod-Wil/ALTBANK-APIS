package org.altbankapi.k48.compensation.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.CPENS_CHEQUEDETAIL (58 columns). PK: IDCHQDETAIL.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "CPENS_CHEQUEDETAIL")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompensationChequeDetail {

    @Id
    @Column(name = "IDCHQDETAIL")
    private BigDecimal idchqdetail;

    @Column(name = "IDCHQGLOBAL")
    private BigDecimal idchqglobal;

    @Column(name = "SENS")
    private BigDecimal sens;

    @Column(name = "CODECENTRE")
    private String codecentre;

    @Column(name = "CODEPAYS")
    private String codepays;

    @Column(name = "DATEGENERATION")
    private LocalDateTime dategeneration;

    @Column(name = "HEUREGENERATION")
    private String heuregeneration;

    @Column(name = "CODEVALEUR")
    private String codevaleur;

    @Column(name = "CODEPARTICIPANT")
    private String codeparticipant;

    @Column(name = "DATEPRESENTATION")
    private LocalDateTime datepresentation;

    @Column(name = "DATEPRESENTAPPLIQUE")
    private LocalDateTime datepresentapplique;

    @Column(name = "NUMEROREMISE")
    private BigDecimal numeroremise;

    @Column(name = "CODEENREG")
    private String codeenreg;

    @Column(name = "CODEDEVISE")
    private String codedevise;

    @Column(name = "NUMEROCHEQUE")
    private BigDecimal numerocheque;

    @Column(name = "MONTANT")
    private BigDecimal montant;

    @Column(name = "RIBTIREUR")
    private String ribtireur;

    @Column(name = "CODBANKEM")
    private String codbankem;

    @Column(name = "CODGUICHETEM")
    private String codguichetem;

    @Column(name = "NUMCPTEEMCLE")
    private String numcpteemcle;

    @Column(name = "NUMCPTEEM")
    private String numcpteem;

    @Column(name = "CLEEM")
    private String cleem;

    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "CODEPARTDEST")
    private String codepartdest;

    @Column(name = "CODEPAYSDESTINAT")
    private String codepaysdestinat;

    @Column(name = "RIBBENEFICIAIRE")
    private String ribbeneficiaire;

    @Column(name = "CODBANKBENF")
    private String codbankbenf;

    @Column(name = "CODGUICHETBENF")
    private String codguichetbenf;

    @Column(name = "NUMCPTEBENEFCLE")
    private String numcptebenefcle;

    @Column(name = "NUMCPTEBENEF")
    private String numcptebenef;

    @Column(name = "CLEBENEF")
    private String clebenef;

    @Column(name = "NOMRAISONSOCBENEF")
    private String nomraisonsocbenef;

    @Column(name = "DATEEMISSION")
    private LocalDateTime dateemission;

    @Column(name = "DATEREGLEMENT")
    private LocalDateTime datereglement;

    @Column(name = "MOTIFREJET")
    private String motifrejet;

    @Column(name = "ZONELIBRE")
    private String zonelibre;

    @Column(name = "EMETTEUR")
    private String emetteur;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "CODUTIMOD")
    private String codutimod;

    @Column(name = "DTECREA")
    private LocalDateTime dtecrea;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODBANKDEST")
    private String codbankdest;

    @Column(name = "CODBANKPROV")
    private String codbankprov;

    @Column(name = "CODGUICHETDEST")
    private String codguichetdest;

    @Column(name = "CODGUICHETPROV")
    private String codguichetprov;

    @Column(name = "NATURE")
    private BigDecimal nature;

    @Column(name = "NOMRAISONSOCTIREUR")
    private String nomraisonsoctireur;

    @Column(name = "ADRTIREUR")
    private String adrtireur;

    @Column(name = "ADRBENEF")
    private String adrbenef;

    @Column(name = "MOTIFREPRESENT")
    private String motifrepresent;

    @Column(name = "ACCVISUEL")
    private String accvisuel;

    @Column(name = "CODMOTIF")
    private String codmotif;

    @Column(name = "DESACCCHQ")
    private String desaccchq;

    @Column(name = "CODDERO")
    private String coddero;

    @Column(name = "LISTEOPPO")
    private String listeoppo;

    @Column(name = "LISTEOPPOCR")
    private String listeoppocr;

    @Column(name = "ETATLGN")
    private String etatlgn;

    @Column(name = "CODMOTIFCPENS")
    private String codmotifcpens;
}
