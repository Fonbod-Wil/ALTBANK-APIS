package org.altbankapi.k48.guarantee.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.guarantee.entity.id.CautionId;

/**
 * Maps table ALTBANK.TBLCAUTION (62 columns). PK: NUMCAUTION, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBLCAUTION")
@Immutable
@IdClass(CautionId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Caution {

    @Id
    @Column(name = "NUMCAUTION")
    private String numcaution;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "NUMDOSSIER")
    private String numdossier;

    @Column(name = "ETAT")
    private String etat;

    @Column(name = "OBJCAUTION")
    private String objcaution;

    @Column(name = "BENCAUTION")
    private String bencaution;

    @Column(name = "DTECAUTION")
    private LocalDateTime dtecaution;

    @Column(name = "DTECALCAUTION")
    private LocalDateTime dtecalcaution;

    @Column(name = "DTEECHCAUTION")
    private LocalDateTime dteechcaution;

    @Column(name = "MONTCAUTION")
    private BigDecimal montcaution;

    @Column(name = "ENGARESTCAUTION")
    private BigDecimal engarestcaution;

    @Column(name = "NBREJOURREEL")
    private String nbrejourreel;

    @Column(name = "TAUXCOMCAUTION")
    private BigDecimal tauxcomcaution;

    @Column(name = "TAUXPENACAUTION")
    private BigDecimal tauxpenacaution;

    @Column(name = "TAUXPROVINIT")
    private BigDecimal tauxprovinit;

    @Column(name = "TAUXPROVFINAL")
    private BigDecimal tauxprovfinal;

    @Column(name = "COMCAUTION")
    private BigDecimal comcaution;

    @Column(name = "TAXECAUTION")
    private BigDecimal taxecaution;

    @Column(name = "DTEANNCAUTION")
    private LocalDateTime dteanncaution;

    @Column(name = "MOTANNCAUTION")
    private String motanncaution;

    @Column(name = "UTIANNCAUTION")
    private String utianncaution;

    @Column(name = "NUMCPTE")
    private String numcpte;

    @Column(name = "NUMCPTEENG")
    private String numcpteeng;

    @Column(name = "NUMCPTEPROV")
    private String numcpteprov;

    @Column(name = "DTEVALEUR")
    private LocalDateTime dtevaleur;

    @Column(name = "ADRESSE")
    private String adresse;

    @Column(name = "CODDEVCAUT")
    private String coddevcaut;

    @Column(name = "ETATOPE")
    private String etatope;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "REFTYPECAUTION")
    private String reftypecaution;

    @Column(name = "PERCAUTION")
    private String percaution;

    @Column(name = "PERSUICAUTION")
    private String persuicaution;

    @Column(name = "PERRETCAUTION")
    private String perretcaution;

    @Column(name = "MONTPROVCAUTION")
    private BigDecimal montprovcaution;

    @Column(name = "CUMLPROV_EXTOURNEE")
    private BigDecimal cumlprovExtournee;

    @Column(name = "CUMLENG_EXTOURNEE")
    private BigDecimal cumlengExtournee;

    @Column(name = "CUMULCOMPER_DEVCPTE")
    private BigDecimal cumulcomperDevcpte;

    @Column(name = "CUMULCOMPER_DEVNAT")
    private BigDecimal cumulcomperDevnat;

    @Column(name = "COMPERIODE_DEVCPTE")
    private BigDecimal comperiodeDevcpte;

    @Column(name = "COMPERIODE_DEVNAT")
    private BigDecimal comperiodeDevnat;

    @Column(name = "COMPERIODE_COMPTA")
    private BigDecimal comperiodeCompta;

    @Column(name = "TAXECOMPERIODE_DEVNAT")
    private BigDecimal taxecomperiodeDevnat;

    @Column(name = "TAXECOMPERIODE_DEVCPTE")
    private BigDecimal taxecomperiodeDevcpte;

    @Column(name = "DTEDERCALCUL")
    private LocalDateTime dtedercalcul;

    @Column(name = "NOMCLIENT")
    private String nomclient;

    @Column(name = "CODCLT")
    private String codclt;

    @Column(name = "DTEMOD")
    private LocalDateTime dtemod;

    @Column(name = "CODTYPEOPE_A")
    private String codtypeopeA;

    @Column(name = "DTEMODIF")
    private LocalDateTime dtemodif;

    @Column(name = "UTI_MOD")
    private String utiMod;

    @Column(name = "COMANNUL")
    private BigDecimal comannul;

    @Column(name = "TAXECOMANNUL")
    private BigDecimal taxecomannul;

    @Column(name = "CODOPE_A")
    private String codopeA;

    @Column(name = "ETATOPE_A")
    private String etatopeA;

    @Column(name = "CODEDERO_OPE")
    private String codederoOpe;

    @Column(name = "DTEMP")
    private LocalDateTime dtemp;

    @Column(name = "CODTYPEOPE")
    private String codtypeope;

    @Column(name = "CODOPE")
    private String codope;

    @Column(name = "MODCOMPTACOM")
    private String modcomptacom;

    @Column(name = "COMPERIODDEV_COMPTA")
    private BigDecimal comperioddevCompta;
}
