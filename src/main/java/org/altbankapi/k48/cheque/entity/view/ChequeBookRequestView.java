package org.altbankapi.k48.cheque.entity.view;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/**
 * Row model for ALTBANK.VUE_CHEQUIERDEMANDE (view, 12 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChequeBookRequestView {

    /** VUE_CHEQUIERDEMANDE.CLIENT_NAME */
    private String clientName;

    /** VUE_CHEQUIERDEMANDE.CLIENT_ADDRESS */
    private String clientAddress;

    /** VUE_CHEQUIERDEMANDE.NUMBER_CHECK_BOOK */
    private BigDecimal numberCheckBook;

    /** VUE_CHEQUIERDEMANDE.NUMBER_LEAVES */
    private BigDecimal numberLeaves;

    /** VUE_CHEQUIERDEMANDE.COUNTRY_CODE */
    private String countryCode;

    /** VUE_CHEQUIERDEMANDE.BANK_CODE */
    private String bankCode;

    /** VUE_CHEQUIERDEMANDE.STATE_CODE */
    private String stateCode;

    /** VUE_CHEQUIERDEMANDE.BRANCH_CODE */
    private String branchCode;

    /** VUE_CHEQUIERDEMANDE.ACCOUNT_NO */
    private String accountNo;

    /** VUE_CHEQUIERDEMANDE.TRANSACTION_CODE */
    private String transactionCode;

    /** VUE_CHEQUIERDEMANDE.CURRENCY_CODE */
    private String currencyCode;

    /** VUE_CHEQUIERDEMANDE.DTEDEMANDE */
    private LocalDateTime dtedemande;
}
