package org.altbankapi.k48.guarantee.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.VUE_GARANTIE (view, 25 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeView {

    /** VUE_GARANTIE.NUMGAR */
    private String numgar;

    /** VUE_GARANTIE.SITUATION */
    private String situation;

    /** VUE_GARANTIE.CODDEV */
    private String coddev;

    /** VUE_GARANTIE.CODAGE */
    private String codage;

    /** VUE_GARANTIE.CODCLIENT */
    private String codclient;

    /** VUE_GARANTIE.REFDOSSIER */
    private String refdossier;

    /** VUE_GARANTIE.CODNATGAR */
    private String codnatgar;

    /** VUE_GARANTIE.NUMCPTE */
    private String numcpte;

    /** VUE_GARANTIE.CODDEVCPTE */
    private String coddevcpte;

    /** VUE_GARANTIE.MONTANT */
    private BigDecimal montant;

    /** VUE_GARANTIE.DTEDEBU */
    private LocalDateTime dtedebu;

    /** VUE_GARANTIE.DTEEXEC */
    private LocalDateTime dteexec;

    /** VUE_GARANTIE.RENOUVAUTO */
    private String renouvauto;

    /** VUE_GARANTIE.PERIODE */
    private BigDecimal periode;

    /** VUE_GARANTIE.CODUTI */
    private String coduti;

    /** VUE_GARANTIE.DTEMOD */
    private LocalDateTime dtemod;

    /** VUE_GARANTIE.MVTSUBIT */
    private String mvtsubit;

    /** VUE_GARANTIE.CODUTI_MOD */
    private String codutiMod;

    /** VUE_GARANTIE.DTECREATION */
    private LocalDateTime dtecreation;

    /** VUE_GARANTIE.MONTANTAFF */
    private BigDecimal montantaff;

    /** VUE_GARANTIE.MONTANTACT */
    private BigDecimal montantact;

    /** VUE_GARANTIE.DTELEVEE */
    private LocalDateTime dtelevee;

    /** VUE_GARANTIE.LIBNATGAR */
    private String libnatgar;

    /** VUE_GARANTIE.CODISODEV */
    private String codisodev;

    /** VUE_GARANTIE.NOMCLIENT */
    private String nomclient;
}
