package org.altbankapi.k48.customer.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.VUE_CLIENT (view, 84 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientView {

    /** VUE_CLIENT.CODMUT */
    private String codmut;

    /** VUE_CLIENT.NOMPRENOM */
    private String nomprenom;

    /** VUE_CLIENT.ADRESSECLT */
    private String adresseclt;

    /** VUE_CLIENT.CODCAT */
    private String codcat;

    /** VUE_CLIENT.CODEPOSTALCLT */
    private String codepostalclt;

    /** VUE_CLIENT.CODGEST */
    private String codgest;

    /** VUE_CLIENT.CODACT */
    private String codact;

    /** VUE_CLIENT.CODPAYS */
    private String codpays;

    /** VUE_CLIENT.CODPROFILCLT */
    private String codprofilclt;

    /** VUE_CLIENT.CONTACTCLT */
    private String contactclt;

    /** VUE_CLIENT.DTEADHESION */
    private LocalDateTime dteadhesion;

    /** VUE_CLIENT.DTEINTCHR */
    private LocalDateTime dteintchr;

    /** VUE_CLIENT.E_MAILCLT */
    private String eMailclt;

    /** VUE_CLIENT.FAXCLT */
    private String faxclt;

    /** VUE_CLIENT.INTERDITCHRCLT */
    private String interditchrclt;

    /** VUE_CLIENT.NOMCLT */
    private String nomclt;

    /** VUE_CLIENT.NUMCASIERCCLT */
    private String numcasiercclt;

    /** VUE_CLIENT.NUMCONTRCLT */
    private String numcontrclt;

    /** VUE_CLIENT.NUMORDRE */
    private String numordre;

    /** VUE_CLIENT.PHONE1CLT */
    private String phone1clt;

    /** VUE_CLIENT.PHONE2CLT */
    private String phone2clt;

    /** VUE_CLIENT.PRENOMCLT */
    private String prenomclt;

    /** VUE_CLIENT.REFBANMUT */
    private String refbanmut;

    /** VUE_CLIENT.REFNATCLIENT */
    private BigDecimal refnatclient;

    /** VUE_CLIENT.REFNATIONBC */
    private String refnationbc;

    /** VUE_CLIENT.REFVILLE */
    private String refville;

    /** VUE_CLIENT.TAXEMUT */
    private String taxemut;

    /** VUE_CLIENT.TELEXCLT */
    private String telexclt;

    /** VUE_CLIENT.CODPAYSNAT */
    private String codpaysnat;

    /** VUE_CLIENT.IBU_CLIENT */
    private String ibuClient;

    /** VUE_CLIENT.DTENAIS */
    private LocalDateTime dtenais;

    /** VUE_CLIENT.DTECREATION */
    private LocalDateTime dtecreation;

    /** VUE_CLIENT.ISSUING_AUTORITY_ID */
    private String issuingAutorityId;

    /** VUE_CLIENT.TYPEMUT */
    private String typemut;

    /** VUE_CLIENT.ID_CONTREPARTY */
    private BigDecimal idContreparty;

    /** VUE_CLIENT.STATUT */
    private String statut;

    /** VUE_CLIENT.DTECREA */
    private LocalDateTime dtecrea;

    /** VUE_CLIENT.CODAGE */
    private String codage;

    /** VUE_CLIENT.CODUTI */
    private String coduti;

    /** VUE_CLIENT.CODUTIMOD */
    private String codutimod;

    /** VUE_CLIENT.DTEMOD */
    private LocalDateTime dtemod;

    /** VUE_CLIENT.MVTSUBIT */
    private String mvtsubit;

    /** VUE_CLIENT.CODPROF */
    private String codprof;

    /** VUE_CLIENT.CODREGMAT */
    private String codregmat;

    /** VUE_CLIENT.CODPAYS_ORG */
    private String codpaysOrg;

    /** VUE_CLIENT.DEPTNAISPER */
    private String deptnaisper;

    /** VUE_CLIENT.COMMNAISPER */
    private String commnaisper;

    /** VUE_CLIENT.PREDTENAISPER */
    private String predtenaisper;

    /** VUE_CLIENT.PRENOMPER */
    private String prenomper;

    /** VUE_CLIENT.NOMPER */
    private String nomper;

    /** VUE_CLIENT.CODTRANREV */
    private String codtranrev;

    /** VUE_CLIENT.SITUATIONFAMPER */
    private String situationfamper;

    /** VUE_CLIENT.REFQLITE */
    private BigDecimal refqlite;

    /** VUE_CLIENT.CODPID */
    private String codpid;

    /** VUE_CLIENT.NUMPIECECLT */
    private String numpiececlt;

    /** VUE_CLIENT.CODQLITE */
    private String codqlite;

    /** VUE_CLIENT.INTITULEQLITE */
    private String intituleqlite;

    /** VUE_CLIENT.DTEDELIVPCLT */
    private LocalDateTime dtedelivpclt;

    /** VUE_CLIENT.LIEUDELIVPCLT */
    private String lieudelivpclt;

    /** VUE_CLIENT.DTEVALPIECECLT */
    private LocalDateTime dtevalpiececlt;

    /** VUE_CLIENT.NOMPERE */
    private String nompere;

    /** VUE_CLIENT.PRENOMPERE */
    private String prenompere;

    /** VUE_CLIENT.NOMNAISMERE */
    private String nomnaismere;

    /** VUE_CLIENT.PRMMRE */
    private String prmmre;

    /** VUE_CLIENT.CODPAYSNAIS */
    private String codpaysnais;

    /** VUE_CLIENT.NUMSECSOC */
    private String numsecsoc;

    /** VUE_CLIENT.STUELLE */
    private String stuelle;

    /** VUE_CLIENT.STATUTCLT */
    private String statutclt;

    /** VUE_CLIENT.SITBANCAIRE */
    private String sitbancaire;

    /** VUE_CLIENT.DTEDEBIB */
    private LocalDateTime dtedebib;

    /** VUE_CLIENT.DTEFINIB */
    private LocalDateTime dtefinib;

    /** VUE_CLIENT.CODPAYSEMIPID */
    private String codpaysemipid;

    /** VUE_CLIENT.RESIDENT */
    private String resident;

    /** VUE_CLIENT.DEPENSEMENS */
    private BigDecimal depensemens;

    /** VUE_CLIENT.PROPRITAIRE */
    private String propritaire;

    /** VUE_CLIENT.CODFORJUR */
    private String codforjur;

    /** VUE_CLIENT.NUMPATENTE */
    private String numpatente;

    /** VUE_CLIENT.NUMREGCOM */
    private String numregcom;

    /** VUE_CLIENT.DTEETAB_RCCM */
    private LocalDateTime dteetabRccm;

    /** VUE_CLIENT.LIEUDEL_RCCM */
    private String lieudelRccm;

    /** VUE_CLIENT.AUTORITE_RCCM */
    private String autoriteRccm;

    /** VUE_CLIENT.INDUSTRIE */
    private String industrie;

    /** VUE_CLIENT.INDUSTRIE_FINANCIERE */
    private String industrieFinanciere;

    /** VUE_CLIENT.CODTAILLE */
    private BigDecimal codtaille;
}
