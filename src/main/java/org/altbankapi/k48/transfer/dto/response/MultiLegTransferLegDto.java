package org.altbankapi.k48.transfer.dto.response;

import java.math.BigDecimal;
import lombok.*;

/** Response DTO for the transfer module. Main source: BQ_DB_VIR_DETAIL. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MultiLegTransferLegDto {

    /** BQ_DB_VIR_DETAIL.ID */
    private BigDecimal id;

    /** BQ_DB_VIR_DETAIL.BANQUE_CODE */
    private String bankCode;

    /** BQ_DB_VIR_DETAIL.GUICHET_CODE */
    private String counterCode;

    /** BQ_DB_VIR_DETAIL.DEV_CPTE_ISO */
    private String currencyIso;

    /** BQ_DB_VIR_DETAIL.INTER_BANK */
    private String interBank;

    /** BQ_DB_VIR_DETAIL.LIB_COMPTE */
    private String accountLabel;

    /** BQ_DB_VIR_DETAIL.MNT_DEV */
    private BigDecimal amount;

    /** BQ_DB_VIR_DETAIL.MNT_DEV_OPE */
    private BigDecimal operationCurrencyAmount;

    /** BQ_DB_VIR_DETAIL.BENEF_NOM */
    private String beneficiaryName;

    /** BQ_DB_VIR_DETAIL.RIB_COMPTE */
    private String rib;
}
