package org.altbankapi.k48.transfer.dto.request;

import java.math.BigDecimal;
import lombok.*;

/** Query parameters / command for the transfer module. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MultiLegTransferFilter {

    /** BQ_DB_VIR.TRANS_ID */
    private BigDecimal transactionId;

    /** BQ_DB_VIR.VIR_MULT_ID */
    private BigDecimal multipleTransferId;
}
