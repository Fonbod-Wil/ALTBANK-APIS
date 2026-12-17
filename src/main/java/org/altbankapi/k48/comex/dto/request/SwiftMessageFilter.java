package org.altbankapi.k48.comex.dto.request;

import lombok.*;

/** Query parameters / command for the comex module. Columns from BQ_EBK_OPE_SWIFT_TRANSFER. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SwiftMessageFilter {

    /** BQ_EBK_OPE_SWIFT_TRANSFER.BENEF_IBAN */
    private String beneficiaryIban;
}
