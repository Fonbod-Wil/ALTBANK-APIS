package org.altbankapi.k48.comex.repository;


import org.altbankapi.k48.comex.entity.TravellersCheque;
import org.altbankapi.k48.comex.entity.id.TravellersChequeId;
import org.altbankapi.k48.comex.repository.spec.TravellersChequeSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link TravellersCheque}: travellers cheques (stock and status).
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLTRAVELCHEQUE</li>
 *   <li>Primary key: NUMTC, CODAGE, CODORGTC ({@link TravellersChequeId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: TravellersChequeDto</li>
 *   <li>Filtering: {@link TravellersChequeSpecifications}</li>
 * </ul>
 */
@Repository
public interface TravellersChequeRepository extends JpaRepository<TravellersCheque, TravellersChequeId> {

    /** A travellers cheque number within a branch (all issuer codes). */
    List<TravellersCheque> findByNumtcAndCodage(String numtc, String codage);
}
