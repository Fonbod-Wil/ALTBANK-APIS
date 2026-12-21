package org.altbankapi.k48.compensation.repository;


import org.altbankapi.k48.compensation.entity.CompensationChequeBatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository for {@link CompensationChequeBatch}: clearing cheque batches (CPENS_CHEQUEGLOBAL).
 *
 * <ul>
 *   <li>Table: ALTBANK.CPENS_CHEQUEGLOBAL</li>
 *   <li>Primary key: IDCHQGLOBAL (BigDecimal)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CompensationItemDto (batch)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface CompensationChequeBatchRepository extends JpaRepository<CompensationChequeBatch, BigDecimal> {

    /** Batches in a given state (ETAT), latest first. */
    List<CompensationChequeBatch> findByEtatOrderByDategenerationDesc(String etat);
}
