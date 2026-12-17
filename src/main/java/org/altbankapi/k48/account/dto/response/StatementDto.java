package org.altbankapi.k48.account.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.*;

/** Response DTO for the account module. Main source: COMPTES. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StatementDto {

    /** COMPTES.CODAGE */
    private String branchCode;

    /** COMPTES.NUMCPTE */
    private String accountNumber;

    /** COMPTES.CODDEV */
    private String currencyCode;

    /** COMPTES.LIBCPTE */
    private String label;

    private LocalDate from;

    private LocalDate to;

    private BigDecimal openingBalance;

    private BigDecimal closingBalance;

    private BigDecimal totalDebits;

    private BigDecimal totalCredits;

    private List<MovementDto> movements;
}
