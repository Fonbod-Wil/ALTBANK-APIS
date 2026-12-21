package org.altbankapi.k48.compensation.repository;


import org.altbankapi.k48.compensation.entity.CompensationChequeNature;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link CompensationChequeNature}: clearing cheque natures (parameter table).
 *
 * <ul>
 *   <li>Table: ALTBANK.CPENS_NATURE_CHEQUE</li>
 *   <li>Primary key: CODNATCHQ (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CompensationItemDto (labels)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface CompensationChequeNatureRepository extends JpaRepository<CompensationChequeNature, String> {

    /** All natures (small parameter table). */
    List<CompensationChequeNature> findAllByOrderByCodnatchqAsc();
}
