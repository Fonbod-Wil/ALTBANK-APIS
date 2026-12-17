package org.altbankapi.k48.regulatory.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.*;

/** Query parameters / command for the regulatory module. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GenerateBalanceCerberCommand {

    /** p DateAu */
    @NotNull
    private LocalDate dateAu;
}
