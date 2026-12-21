package org.altbankapi.k48.eod.repository;


import org.altbankapi.k48.eod.entity.ClosingCondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link ClosingCondition}: closing (arrete) conditions: rates and fees.
 *
 * <ul>
 *   <li>Table: ALTBANK.COND_ARRETE</li>
 *   <li>Primary key: REFCONDARRETE (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: AccountClosureDto (conditions)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface ClosingConditionRepository extends JpaRepository<ClosingCondition, String> {

    /** All closing conditions (small parameter table). */
    List<ClosingCondition> findAllByOrderByRefcondarreteAsc();
}
