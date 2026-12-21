package org.altbankapi.k48.reference.repository;


import org.altbankapi.k48.reference.entity.Currency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for {@link Currency}: currencies (DEVISE).
 *
 * <ul>
 *   <li>Table: ALTBANK.DEVISE</li>
 *   <li>Primary key: CODDEV (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CurrencyDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface CurrencyRepository extends JpaRepository<Currency, String> {

    /** All currencies (small reference table). */
    List<Currency> findAllByOrderByCoddevAsc();

    /** A currency by its ISO code. */
    Optional<Currency> findFirstByCodisodev(String codisodev);
}
