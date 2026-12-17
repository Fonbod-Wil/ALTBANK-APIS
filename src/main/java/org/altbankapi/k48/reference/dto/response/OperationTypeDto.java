package org.altbankapi.k48.reference.dto.response;

import lombok.*;

/** Response DTO for the reference module. Main source: TYPE_OPERATION. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OperationTypeDto {

    /** TYPE_OPERATION.CODTYPEOPE */
    private String code;

    /** TYPE_OPERATION.LIBTYPEOPE */
    private String label;

    /** TYPE_OPERATION.CODJN */
    private String journalCode;

    /** TYPE_OPERATION.NATURE_TYPEOPE */
    private String nature;
}
