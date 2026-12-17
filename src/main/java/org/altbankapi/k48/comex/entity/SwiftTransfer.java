package org.altbankapi.k48.comex.entity;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.BQ_EBK_OPE_SWIFT_TRANSFER (11 columns). PK: OPERATION_ID.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 */
@Entity
@Table(name = "BQ_EBK_OPE_SWIFT_TRANSFER")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SwiftTransfer {

    @Id
    @Column(name = "OPERATION_ID")
    private BigDecimal operationId;

    @Column(name = "BENEF_ADD")
    private String benefAdd;

    @Column(name = "BENEF_BANK_ADD")
    private String benefBankAdd;

    @Column(name = "BENEF_BANK_NAME")
    private String benefBankName;

    @Column(name = "BENEF_IBAN")
    private String benefIban;

    @Column(name = "BENEF_NAME")
    private String benefName;

    @Column(name = "DEBIT_AMOUNT")
    private BigDecimal debitAmount;

    @Column(name = "INTER_BANK_NAME")
    private String interBankName;

    @Column(name = "INTER_BANK_SWIFT")
    private String interBankSwift;

    @Column(name = "MOTIF_REJET")
    private String motifRejet;

    @Column(name = "BENEF_ROUTING")
    private String benefRouting;
}
