package org.altbankapi.k48.guarantee.repository;


import org.altbankapi.k48.guarantee.entity.CautionRelease;
import org.altbankapi.k48.guarantee.entity.id.CautionReleaseId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link CautionRelease}: releases of cautions (TBLLEVCAUTION).
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLLEVCAUTION</li>
 *   <li>Primary key: REFLEVCAUTION, CODAGE ({@link CautionReleaseId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CautionDto (releases)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface CautionReleaseRepository extends JpaRepository<CautionRelease, CautionReleaseId> {

    /** Releases of one caution, latest first. */
    List<CautionRelease> findByNumcautionAndCodageOrderByDtelevcautionDesc(String numcaution, String codage);
}
