package org.altbankapi.k48.customer.repository;


import org.altbankapi.k48.customer.entity.CustomerOpposition;
import org.altbankapi.k48.customer.entity.id.CustomerOppositionId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link CustomerOpposition}: oppositions placed on a customer (OPPO_MUT).
 *
 * <ul>
 *   <li>Table: ALTBANK.OPPO_MUT</li>
 *   <li>Primary key: REFOPPCLT, CODAGE ({@link CustomerOppositionId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: OppositionDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface CustomerOppositionRepository extends JpaRepository<CustomerOpposition, CustomerOppositionId> {

    /** Oppositions of one customer, latest first. */
    List<CustomerOpposition> findByCodmutOrderByDteoppomutDesc(String codmut);

    /** Customer oppositions attached to one account. */
    List<CustomerOpposition> findByNumcpteAndCoddevcpteAndCodagecpte(String numcpte, String coddevcpte, String codagecpte);
}
