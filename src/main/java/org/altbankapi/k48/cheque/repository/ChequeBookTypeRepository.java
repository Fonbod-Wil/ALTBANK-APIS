package org.altbankapi.k48.cheque.repository;


import org.altbankapi.k48.cheque.entity.ChequeBookType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link ChequeBookType}: cheque book types (parameter table).
 *
 * <ul>
 *   <li>Table: ALTBANK.TYPE_CHEQUIER</li>
 *   <li>Primary key: REFTCHR (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ChequeTypeDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface ChequeBookTypeRepository extends JpaRepository<ChequeBookType, String> {

    /** Cheque book types offered by a branch in a currency. */
    List<ChequeBookType> findByCodageAndCoddevOrderByReftchrAsc(String codage, String coddev);
}
