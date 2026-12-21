package org.altbankapi.k48.customer.repository;


import org.altbankapi.k48.customer.entity.Shareholder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Shareholder}: shareholders of a legal entity (BK_ACTIONNAIRE).
 *
 * <ul>
 *   <li>Table: ALTBANK.BK_ACTIONNAIRE</li>
 *   <li>Primary key: REFACTIONNAIRE (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: RelatedPartyDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface ShareholderRepository extends JpaRepository<Shareholder, String> {

    /** Shareholders of one customer. */
    List<Shareholder> findByCodclient(String codclient);
}
