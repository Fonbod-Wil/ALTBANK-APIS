package org.altbankapi.k48.regulatory.repository;


import org.altbankapi.k48.regulatory.entity.ReportingPeriod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository for {@link ReportingPeriod}: regulatory reporting periods (ALTCERBER.TBL_PERIODE).
 *
 * <ul>
 *   <li>Table: ALTCERBER.TBL_PERIODE</li>
 *   <li>Primary key: REFPERIODE (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ReportingPeriodDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface ReportingPeriodRepository extends JpaRepository<ReportingPeriod, String> {

    /** Periods of one fiscal year. */
    List<ReportingPeriod> findByExerciceOrderByDtedebutAsc(BigDecimal exercice);

    /** The current period (PERIODE_COURANTE flag). */
    Optional<ReportingPeriod> findFirstByPeriodeCouranteOrderByDtedebutDesc(BigDecimal periodeCourante);

    /** Periods by validity flag (VALIDE). */
    List<ReportingPeriod> findByValideOrderByDtedebutDesc(String valide);
}
