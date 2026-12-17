package org.altbankapi.k48.customer.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the customer module. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OppositionDto {

    /** CUSTOMER or ACCOUNT */
    private String scope;

    /** OPPO_MUT.REFOPPCLT / OPPO_CPTE.REFOPPOCPTE */
    private BigDecimal reference;

    /** OPPO_MUT.CODAGE */
    private String branchCode;

    /** OPPO_MUT.CODMUT */
    private String customerCode;

    /** OPPO_CPTE.NUMCPTE */
    private String accountNumber;

    /** OPPO_CPTE.CODDEV */
    private String currencyCode;

    /** DTEOPPOMUT / DTEOPPOCPTE */
    private LocalDateTime oppositionDate;

    /** MOTOPPOMUT / MOTOPPOCPTE */
    private String reason;

    /** SENSOPPO / SENS */
    private String direction;

    /** OPPO_MUT.CODTYPEOPP */
    private String typeCode;
}
