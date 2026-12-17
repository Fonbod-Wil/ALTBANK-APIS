package org.altbankapi.k48.transfer.dto.response;

import java.math.BigDecimal;
import java.util.List;
import lombok.*;

/** Response DTO for the transfer module. Main source: BQ_DB_VIR. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MultiLegTransferDto {

    /** BQ_DB_VIR.TRANS_ID */
    private BigDecimal transactionId;

    /** BQ_DB_VIR.VIR_MULT_ID */
    private BigDecimal multipleTransferId;

    private List<MultiLegTransferLegDto> legs;
}
