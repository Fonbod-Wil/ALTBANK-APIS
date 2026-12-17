package org.altbankapi.k48.account.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.*;

/** Query parameters / command for the account module. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovementFilter {

    @NotNull
    private LocalDate from;

    @NotNull
    private LocalDate to;
}
