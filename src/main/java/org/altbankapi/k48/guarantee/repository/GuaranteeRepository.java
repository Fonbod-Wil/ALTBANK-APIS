package org.altbankapi.k48.guarantee.repository;


import org.altbankapi.k48.guarantee.entity.Guarantee;
import org.altbankapi.k48.guarantee.entity.id.GuaranteeId;
import org.altbankapi.k48.guarantee.repository.spec.GuaranteeSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Guarantee}: guarantees taken as security (GARANTIE).
 *
 * <ul>
 *   <li>Table: ALTBANK.GARANTIE</li>
 *   <li>Primary key: NUMGAR, CODAGE ({@link GuaranteeId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: GuaranteeDto (base table; lists use GuaranteeViewRepository)</li>
 *   <li>Filtering: {@link GuaranteeSpecifications}</li>
 * </ul>
 */
@Repository
public interface GuaranteeRepository extends JpaRepository<Guarantee, GuaranteeId> {

    /** Guarantees of one customer. */
    List<Guarantee> findByCodclient(String codclient);
}
