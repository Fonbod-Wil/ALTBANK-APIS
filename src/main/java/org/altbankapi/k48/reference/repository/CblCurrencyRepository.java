package org.altbankapi.k48.reference.repository;


import org.altbankapi.k48.reference.entity.CblCurrency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for {@link CblCurrency}: central-bank (CBL) currency rates.
 *
 * <ul>
 *   <li>Table: ALTBANK.CBL_DEVISE</li>
 *   <li>Primary key: CURRENCY_CODE (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CurrencyDto (CBL rate)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface CblCurrencyRepository extends JpaRepository<CblCurrency, String> {

    /** All CBL currency rows (small reference table). */
    List<CblCurrency> findAllByOrderByCurrencyCodeAsc();

    /** The latest CBL rate of one ISO currency. */
    Optional<CblCurrency> findFirstByCurrencyIsoCodeOrderByDteComptableDesc(String currencyIsoCode);
}
