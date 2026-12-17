package org.altbankapi.k48.account.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the account module. Main source: MANDATAIRES. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SignatureDto {

    /** MANDATAIRES.CODAGE */
    private String branchCode;

    /** MANDATAIRES.CODMAND */
    private BigDecimal mandataryId;

    /** MANDATAIRES.NOMPRENOMMAND */
    private String fullName;

    /** MANDATAIRES.CODCLIENT */
    private String customerCode;

    /** MANDATAIRES.NUMCPTE */
    private String accountNumber;

    /** MANDATAIRES.CODDEV */
    private String currencyCode;

    /** MANDATAIRES.CODPID */
    private String idDocumentType;

    /** MANDATAIRES.NUMPIECEMAND */
    private String idDocumentNumber;

    /** MANDATAIRES.DTEVALPIECEMAND */
    private LocalDateTime idExpiryDate;

    /** MANDATAIRES.ADRESSEMAND */
    private String address;

    /** MANDATAIRES.PHONE1MAND */
    private String phone1;

    /** MANDATAIRES.PHONE2MAND */
    private String phone2;
}
