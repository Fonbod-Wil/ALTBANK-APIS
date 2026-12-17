package org.altbankapi.k48.reference.dto.response;

import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the reference module. Main source: AGENCE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BranchDto {

    /** AGENCE.CODAGE */
    private String code;

    /** AGENCE.NOMAGE */
    private String name;

    /** AGENCE.ADRAGE */
    private String address;

    /** AGENCE.TELAGE */
    private String phone;

    /** AGENCE.MAILAGE */
    private String email;

    /** AGENCE.LOCAGE */
    private String location;

    /** AGENCE.CODBNK */
    private String bankCode;

    /** AGENCE.CODGUICHET */
    private String counterCode;

    /** AGENCE.ETATAGE */
    private String status;

    /** AGENCE.TYPEAGE */
    private String branchType;

    /** AGENCE.DTECOMPAGE */
    private LocalDateTime accountingDate;
}
