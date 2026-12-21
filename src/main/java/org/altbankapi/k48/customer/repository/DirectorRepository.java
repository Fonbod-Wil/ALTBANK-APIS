package org.altbankapi.k48.customer.repository;


import org.altbankapi.k48.customer.entity.Director;
import org.altbankapi.k48.customer.entity.id.DirectorId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Director}: directors of a legal entity (BK_DIRIGEANT).
 *
 * <ul>
 *   <li>Table: ALTBANK.BK_DIRIGEANT</li>
 *   <li>Primary key: CODCLIENT, ID_TIERS ({@link DirectorId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: RelatedPartyDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface DirectorRepository extends JpaRepository<Director, DirectorId> {

    /** Directors of one customer. */
    List<Director> findByCodclient(String codclient);
}
