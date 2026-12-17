package org.altbankapi.k48.guarantee.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the guarantee module. Main source: VUE_GARANTIE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuaranteeDto {

    /** VUE_GARANTIE.NUMGAR */
    private String guaranteeNumber;

    /** VUE_GARANTIE.CODAGE */
    private String branchCode;

    /** VUE_GARANTIE.CODCLIENT */
    private String customerCode;

    /** VUE_GARANTIE.NOMCLIENT */
    private String customerName;

    /** VUE_GARANTIE.CODNATGAR */
    private String natureCode;

    /** VUE_GARANTIE.LIBNATGAR */
    private String natureLabel;

    /** VUE_GARANTIE.REFDOSSIER */
    private String fileReference;

    /** VUE_GARANTIE.SITUATION */
    private String status;

    /** VUE_GARANTIE.CODDEV */
    private String currencyCode;

    /** VUE_GARANTIE.CODISODEV */
    private String currencyIso;

    /** VUE_GARANTIE.MONTANT */
    private BigDecimal amount;

    /** VUE_GARANTIE.MONTANTAFF */
    private BigDecimal allocatedAmount;

    /** VUE_GARANTIE.MONTANTACT */
    private BigDecimal currentAmount;

    /** VUE_GARANTIE.NUMCPTE */
    private String accountNumber;

    /** VUE_GARANTIE.DTEDEBU */
    private LocalDateTime startDate;

    /** VUE_GARANTIE.DTEEXEC */
    private LocalDateTime executionDate;

    /** VUE_GARANTIE.DTELEVEE */
    private LocalDateTime releaseDate;

    /** VUE_GARANTIE.RENOUVAUTO */
    private String autoRenewal;
}
