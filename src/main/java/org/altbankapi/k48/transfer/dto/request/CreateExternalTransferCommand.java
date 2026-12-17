package org.altbankapi.k48.transfer.dto.request;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import lombok.*;

/**
 * Body of POST /api/v1/transfers/external.
 * Server-side only, never accepted from the client: REFVIR (SEQ_VIREMENT), ETATVIR, DTECOMP, CODUTI, CODOPE, COMMISSION, TAXE.
 * The idempotency key travels in the Idempotency-Key header.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateExternalTransferCommand {

    /** VIREMENT.CODAGE */
    @NotBlank
    private String branchCode;

    /** VIREMENT.CODTYPEOPE */
    @NotBlank
    @Pattern(regexp = "3|13|206", message = "operationTypeCode must be 3, 13 or 206")
    private String operationTypeCode;

    /** VIREMENT.MONTVIR */
    @NotNull
    @Positive
    private BigDecimal amount;

    /** VIREMENT.CODDEV */
    @NotBlank
    private String currencyCode;

    /** VIREMENT.CPTEADEBITER */
    @NotBlank
    private String debitAccount;

    /** VIREMENT.CODDEV_CPTEDB */
    @NotBlank
    private String debitCurrencyCode;

    /** VIREMENT.CODCLIENTOD */
    @NotBlank
    private String originatorCustomerCode;

    /** VIREMENT.DONNEUR_ORDRE */
    @NotBlank
    private String originator;

    /** VIREMENT.ADRESSE_ORD */
    private String originatorAddress;

    /** VIREMENT.BENEFICIAIRE */
    @NotBlank
    private String beneficiary;

    /** VIREMENT.COMPTE_BENEF */
    @NotBlank
    private String beneficiaryAccount;

    /** VIREMENT.ADRBENEFVIR */
    private String beneficiaryAddress;

    /** VIREMENT.CODBNK */
    @NotBlank
    private String bankCode;

    /** VIREMENT.CODGUICHET */
    private String counterCode;

    /** VIREMENT.DOMICILIATION */
    private String domiciliation;

    /** VIREMENT.MOTIF */
    @NotBlank
    private String reason;
}
