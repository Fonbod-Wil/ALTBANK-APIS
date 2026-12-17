package org.altbankapi.k48.comex.dto.response;

import java.math.BigDecimal;
import lombok.*;

/** Response DTO for the comex module. Main source: BQ_EBK_OPE_SWIFT_TRANSFER. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SwiftMessageDto {

    /** BQ_EBK_OPE_SWIFT_TRANSFER.OPERATION_ID */
    private BigDecimal operationId;

    /** BQ_EBK_OPE_SWIFT_TRANSFER.DEBIT_AMOUNT */
    private BigDecimal debitAmount;

    /** BQ_EBK_OPE_SWIFT_TRANSFER.BENEF_NAME */
    private String beneficiaryName;

    /** BQ_EBK_OPE_SWIFT_TRANSFER.BENEF_ADD */
    private String beneficiaryAddress;

    /** BQ_EBK_OPE_SWIFT_TRANSFER.BENEF_IBAN */
    private String beneficiaryIban;

    /** BQ_EBK_OPE_SWIFT_TRANSFER.BENEF_BANK_NAME */
    private String beneficiaryBankName;

    /** BQ_EBK_OPE_SWIFT_TRANSFER.BENEF_BANK_ADD */
    private String beneficiaryBankAddress;

    /** BQ_EBK_OPE_SWIFT_TRANSFER.BENEF_ROUTING */
    private String beneficiaryRouting;

    /** BQ_EBK_OPE_SWIFT_TRANSFER.INTER_BANK_NAME */
    private String intermediaryBankName;

    /** BQ_EBK_OPE_SWIFT_TRANSFER.INTER_BANK_SWIFT */
    private String intermediaryBankSwift;

    /** BQ_EBK_OPE_SWIFT_TRANSFER.MOTIF_REJET */
    private String rejectionReason;
}
