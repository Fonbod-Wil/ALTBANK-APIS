package org.altbankapi.k48.comex.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the comex module. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillDto {

    /** FREE_BILL_(TBLEFFETLIBRE) or DOMICILED_(EFFET) */
    private String source;

    /** REFEFF or NUMDOMEFFET */
    private String reference;

    /** TBLEFFETLIBRE.CODAGE */
    private String branchCode;

    /** NUMEFF or NUMEFFET */
    private String billNumber;

    /** MONTEFF or MONTEFFET */
    private BigDecimal amount;

    /** NUMCPTE or NUMCPTE_TIRE */
    private String accountNumber;

    /** TBLEFFETLIBRE.CODDEV */
    private String currencyCode;

    /** ETATEFF or ETATEFFET */
    private String status;

    /** DTEECHEFF or ECHEANCE_EFFET */
    private LocalDateTime dueDate;

    /** EFFET.NOM_TIRE */
    private String draweeName;

    /** EFFET.NOM_TIREUR */
    private String drawerName;
}
