package org.altbankapi.k48.reference.repository;


import org.altbankapi.k48.reference.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for {@link Country}: countries (PAYS).
 *
 * <ul>
 *   <li>Table: ALTBANK.PAYS</li>
 *   <li>Primary key: CODPAYS (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CountryDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface CountryRepository extends JpaRepository<Country, String> {

    /** All countries (small reference table). */
    List<Country> findAllByOrderByNompaysAsc();

    /** A country by its ISO code. */
    Optional<Country> findFirstByCodisopays(String codisopays);
}
