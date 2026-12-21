package org.altbankapi.k48.eod.repository;


import org.altbankapi.k48.eod.entity.ClosingPeriod;
import org.altbankapi.k48.eod.entity.id.ClosingPeriodId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link ClosingPeriod}: closing periods (HIST_DATE_ARRETE).
 *
 * <ul>
 *   <li>Table: ALTBANK.HIST_DATE_ARRETE</li>
 *   <li>Primary key: REF_PERIODE, CODAGE ({@link ClosingPeriodId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: support (no DTO yet)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface ClosingPeriodRepository extends JpaRepository<ClosingPeriod, ClosingPeriodId> {

    /** Closing periods of a branch, latest first. */
    List<ClosingPeriod> findByCodageOrderByRefPeriodeDesc(String codage);
}
