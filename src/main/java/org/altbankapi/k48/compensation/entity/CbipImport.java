package org.altbankapi.k48.compensation.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.HISTO_CBIP (5 columns). PK: NUMERO_IMPORT.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "HISTO_CBIP")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CbipImport {

    @Id
    @Column(name = "NUMERO_IMPORT")
    private BigDecimal numeroImport;

    @Column(name = "DATE_IMPORT")
    private LocalDateTime dateImport;

    @Column(name = "CODUTI")
    private String coduti;

    @Column(name = "REF_FICHIER_CBIP")
    private String refFichierCbip;

    @Column(name = "EMETTEUR")
    private String emetteur;
}
