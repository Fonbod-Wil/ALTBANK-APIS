package org.altbankapi.k48.cheque.entity.view;

import java.math.BigDecimal;
import lombok.*;

/**
 * Row model for ALTBANK.CHAP_IMPAYE (table with no primary key, 6 columns).
 * Not a JPA @Entity: there is no reliable @Id. Read it with JdbcClient.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UnpaidChapter {

    /** CHAP_IMPAYE.ID */
    private BigDecimal id;

    /** CHAP_IMPAYE.CODTYPEPAR */
    private String codtypepar;

    /** CHAP_IMPAYE.CODPARM */
    private String codparm;

    /** CHAP_IMPAYE.LIBELLE */
    private String libelle;

    /** CHAP_IMPAYE.CODCHAP */
    private String codchap;

    /** CHAP_IMPAYE.ID_ISLAM */
    private BigDecimal idIslam;
}
