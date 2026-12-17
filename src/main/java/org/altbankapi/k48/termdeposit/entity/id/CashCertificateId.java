package org.altbankapi.k48.termdeposit.entity.id;

import java.io.Serializable;
import lombok.*;

/** Composite primary key of ALTBANK.BON_DE_CAISSE: (NUMBC, CODAGE). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CashCertificateId implements Serializable {
    private String numbc;
    private String codage;
}
