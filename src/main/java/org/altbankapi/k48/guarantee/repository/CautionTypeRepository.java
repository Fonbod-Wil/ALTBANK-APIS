package org.altbankapi.k48.guarantee.repository;


import org.altbankapi.k48.guarantee.entity.CautionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link CautionType}: caution types (parameter table).
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLTYPECAUTION</li>
 *   <li>Primary key: REFTYPECAUTION (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CautionDto (labels)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface CautionTypeRepository extends JpaRepository<CautionType, String> {

    /** All caution types (small parameter table). */
    List<CautionType> findAllByOrderByReftypecautionAsc();
}
