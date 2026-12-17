package org.altbankapi.k48.manager.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.GESTIONNAIRE (18 columns). PK: CODGEST.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "GESTIONNAIRE")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountManager {

    @Id
    @Column(name = "CODGEST")
    private String codgest;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "NOM")
    private String nom;

    @Column(name = "MAIL")
    private String mail;

    @Column(name = "TELEPHONE")
    private String telephone;

    @Column(name = "MNT_FOR_PROV")
    private BigDecimal mntForProv;

    @Column(name = "MNT_FOR_PESC")
    private BigDecimal mntForPesc;

    @Column(name = "MNT_MAX_AUTO")
    private BigDecimal mntMaxAuto;

    @Column(name = "MNT_FOR_DES_APL")
    private BigDecimal mntForDesApl;

    @Column(name = "MNT_LIM_AUTO")
    private BigDecimal mntLimAuto;

    @Column(name = "POUR_DEP_SUR_AUTO")
    private BigDecimal pourDepSurAuto;

    @Column(name = "POUR_DEP_SUR_APL")
    private BigDecimal pourDepSurApl;

    @Column(name = "DATE_OUV")
    private LocalDateTime dateOuv;

    @Column(name = "DATE_MOD")
    private LocalDateTime dateMod;

    @Column(name = "UTI_ADD")
    private String utiAdd;

    @Column(name = "UTI_MOD")
    private String utiMod;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODAGE")
    private String codage;
}
