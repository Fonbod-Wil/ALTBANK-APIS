package org.altbankapi.k48.moneyservice.entity;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;

/**
 * Maps table ALTBANK.BQ_DB_FLASH_TRANSFERT (10 columns). PK: TRANS_ID.
 * Read-only (@Immutable): Hibernate will not issue UPDATEs for this entity.
 * SECRET_CODE (withdrawal code) is deliberately not mapped. Do not add it.
 */
@Entity
@Table(name = "BQ_DB_FLASH_TRANSFERT")
@Immutable
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlashTransfer {

    @Id
    @Column(name = "TRANS_ID")
    private BigDecimal transId;

    @Column(name = "BENEF_NAME")
    private String benefName;

    @Column(name = "BENEF_PHONE")
    private String benefPhone;

    @Column(name = "MONT_FRAIS")
    private BigDecimal montFrais;

    @Column(name = "RECEIVER_COUNTRY")
    private String receiverCountry;

    @Column(name = "RECEIVER_CURRENCY")
    private String receiverCurrency;

    @Column(name = "REFERENCE_NUMBER")
    private String referenceNumber;

    @Column(name = "SENDER_COUNTRY")
    private String senderCountry;

    @Column(name = "SENDER_CURR")
    private String senderCurr;

    @Column(name = "SENDER_PHONE")
    private String senderPhone;
}
