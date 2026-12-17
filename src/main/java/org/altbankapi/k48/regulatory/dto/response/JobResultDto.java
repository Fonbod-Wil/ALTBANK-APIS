package org.altbankapi.k48.regulatory.dto.response;

import java.time.LocalDateTime;
import lombok.*;

/** Response DTO for the regulatory module. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobResultDto {

    private String jobId;

    /** QUEUED, RUNNING, SUCCEEDED, FAILED */
    private String status;

    /** BOOLEAN returned by the function */
    private Boolean success;

    /** p cMessage */
    private String message;

    private LocalDateTime startedAt;

    private LocalDateTime finishedAt;
}
