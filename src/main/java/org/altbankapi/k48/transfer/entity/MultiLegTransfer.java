package org.altbankapi.k48.transfer.entity;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.BQ_DB_VIR (2 columns). PK: TRANS_ID.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "BQ_DB_VIR")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MultiLegTransfer {

    @Id
    @Column(name = "TRANS_ID")
    private BigDecimal transId;

    @Column(name = "VIR_MULT_ID")
    private BigDecimal virMultId;
}
