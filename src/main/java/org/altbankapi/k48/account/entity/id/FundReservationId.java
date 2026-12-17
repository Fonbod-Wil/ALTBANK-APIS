package org.altbankapi.k48.account.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.RESERVATION_FOND: (REF_RESERVATION, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FundReservationId implements Serializable {
    private String refReservation;
    private String codage;
}
