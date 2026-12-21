package org.altbankapi.k48.customer.repository;


import org.altbankapi.k48.customer.entity.Guardian;
import org.altbankapi.k48.customer.entity.id.GuardianId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Guardian}: guardians (BK_TUTEUR).
 *
 * <ul>
 *   <li>Table: ALTBANK.BK_TUTEUR</li>
 *   <li>Primary key: CODCLIENT, ID_TIERS ({@link GuardianId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: RelatedPartyDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface GuardianRepository extends JpaRepository<Guardian, GuardianId> {

    /** Guardians of one customer. */
    List<Guardian> findByCodclient(String codclient);
}
