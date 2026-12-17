package org.altbankapi.k48.eod.dto.response;

import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the eod module. Main source: PROG_FIN_JOURNEE. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EodProgramDto {

    /** PROG_FIN_JOURNEE.REFPROG */
    private String reference;

    /** PROG_FIN_JOURNEE.CODAGE */
    private String branchCode;

    /** PROG_FIN_JOURNEE.LIBPROG */
    private String label;

    /** PROG_FIN_JOURNEE.DTECREA */
    private LocalDateTime creationDate;

    /** PROG_FIN_JOURNEE.STARTED */
    private String started;

    /** PROG_FIN_JOURNEE.EXECUTED */
    private String executed;

    /** PROG_FIN_JOURNEE.BLOQUANT */
    private String blocking;

    /** PROG_FIN_JOURNEE.DISABLED */
    private String disabled;
}
