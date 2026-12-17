package org.altbankapi.k48.comex.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.altbankapi.k48.comex.entity.id.TravellersChequeSupplyId;

/**
 * Maps table ALTBANK.TBLAPPROTRAVELCHEQUE (20 columns). PK: REFAPPROTC, CODAGE.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "TBLAPPROTRAVELCHEQUE")
@Immutable
@IdClass(TravellersChequeSupplyId.class)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TravellersChequeSupply {

    @Id
    @Column(name = "REFAPPROTC")
    private String refapprotc;

    @Id
    @Column(name = "CODAGE")
    private String codage;

    @Column(name = "ETATOPE")
    private String etatope;

    @Column(name = "DTEAPPROTC")
    private LocalDateTime dteapprotc;

    @Column(name = "MOTIFAPPROTC")
    private String motifapprotc;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "CODUTI_FOR")
    private String codutiFor;

    @Column(name = "MVTSUBIT")
    private String mvtsubit;

    @Column(name = "CODCAIS")
    private String codcais;

    @Column(name = "CODCAIS_ORI")
    private String codcaisOri;

    @Column(name = "CODORGTC")
    private String codorgtc;

    @Column(name = "CODAGEAPPROTC")
    private String codageapprotc;

    @Column(name = "ORIGINAPPROVTC")
    private String originapprovtc;

    @Column(name = "CODAGEPROV")
    private String codageprov;

    @Column(name = "TYPEAPPROTC")
    private String typeapprotc;

    @Column(name = "CODDEV")
    private String coddev;

    @Column(name = "CODOPE")
    private String codope;

    @Column(name = "REFLETTRAGE")
    private String reflettrage;

    @Column(name = "MOTIFDESACORD")
    private String motifdesacord;

    @Column(name = "SITAPPROV")
    private String sitapprov;
}
