package org.altbankapi.k48.compensation.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.HISTO_CBIP_DETAIL (table with no primary key, 18 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CbipImportDetail {

    /** HISTO_CBIP_DETAIL.NUMERO */
    private BigDecimal numero;

    /** HISTO_CBIP_DETAIL.NUMERO_IMPORT */
    private BigDecimal numeroImport;

    /** HISTO_CBIP_DETAIL.CODE_TYPE_TRANSACT */
    private String codeTypeTransact;

    /** HISTO_CBIP_DETAIL.DATE_TRANSACT */
    private LocalDateTime dateTransact;

    /** HISTO_CBIP_DETAIL.CODE_NAT_TRANSACT */
    private String codeNatTransact;

    /** HISTO_CBIP_DETAIL.NUMERO_COMPTE */
    private String numeroCompte;

    /** HISTO_CBIP_DETAIL.CLE_COMPTE */
    private String cleCompte;

    /** HISTO_CBIP_DETAIL.LIB_TRANSACT */
    private String libTransact;

    /** HISTO_CBIP_DETAIL.DATE_VALEUR */
    private LocalDateTime dateValeur;

    /** HISTO_CBIP_DETAIL.NUMERO_EVT */
    private String numeroEvt;

    /** HISTO_CBIP_DETAIL.MONTANT_XAF */
    private String montantXaf;

    /** HISTO_CBIP_DETAIL.CODDEV */
    private String coddev;

    /** HISTO_CBIP_DETAIL.MONTANT_EURO */
    private String montantEuro;

    /** HISTO_CBIP_DETAIL.SENS_OPERATION */
    private String sensOperation;

    /** HISTO_CBIP_DETAIL.LIB_OPERATION */
    private String libOperation;

    /** HISTO_CBIP_DETAIL.LIB_COMPLEMENTAIRE */
    private String libComplementaire;

    /** HISTO_CBIP_DETAIL.STATUT */
    private String statut;

    /** HISTO_CBIP_DETAIL.ERREUR */
    private String erreur;
}
