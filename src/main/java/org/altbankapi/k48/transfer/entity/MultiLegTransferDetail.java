package org.altbankapi.k48.transfer.entity;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.BQ_DB_VIR_DETAIL (11 columns). PK: ID.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "BQ_DB_VIR_DETAIL")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MultiLegTransferDetail {

    @Id
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "BANQUE_CODE")
    private String banqueCode;

    @Column(name = "GUICHET_CODE")
    private String guichetCode;

    @Column(name = "DEV_CPTE_ISO")
    private String devCpteIso;

    @Column(name = "INTER_BANK")
    private String interBank;

    @Column(name = "LIB_COMPTE")
    private String libCompte;

    @Column(name = "MNT_DEV_OPE")
    private BigDecimal mntDevOpe;

    @Column(name = "MNT_DEV")
    private BigDecimal mntDev;

    @Column(name = "BENEF_NOM")
    private String benefNom;

    @Column(name = "RIB_COMPTE")
    private String ribCompte;

    @Column(name = "VIR_MULT_ID")
    private BigDecimal virMultId;
}
