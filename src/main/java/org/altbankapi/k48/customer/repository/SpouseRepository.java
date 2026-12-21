package org.altbankapi.k48.customer.repository;


import org.altbankapi.k48.customer.entity.Spouse;
import org.altbankapi.k48.customer.entity.id.SpouseId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Spouse}: spouses (BK_CONJOINT).
 *
 * <ul>
 *   <li>Table: ALTBANK.BK_CONJOINT</li>
 *   <li>Primary key: CODCLIENT, ID_TIERS ({@link SpouseId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: RelatedPartyDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface SpouseRepository extends JpaRepository<Spouse, SpouseId> {

    /** Spouse records of one customer. */
    List<Spouse> findByCodclient(String codclient);
}
