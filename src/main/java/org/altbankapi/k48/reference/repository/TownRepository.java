package org.altbankapi.k48.reference.repository;


import org.altbankapi.k48.reference.entity.Town;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Town}: towns (VILLE).
 *
 * <ul>
 *   <li>Table: ALTBANK.VILLE</li>
 *   <li>Primary key: CODVIL (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: TownDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface TownRepository extends JpaRepository<Town, String> {

    /** All towns (small reference table). */
    List<Town> findAllByOrderByNomvilAsc();

    /** Towns of one country. */
    List<Town> findByCodpaysOrderByNomvilAsc(String codpays);
}
