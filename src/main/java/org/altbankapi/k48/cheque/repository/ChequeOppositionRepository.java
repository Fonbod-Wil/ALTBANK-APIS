package org.altbankapi.k48.cheque.repository;


import org.altbankapi.k48.cheque.entity.ChequeOpposition;
import org.altbankapi.k48.cheque.entity.id.ChequeOppositionId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link ChequeOpposition}: cheque oppositions (stop payments).
 *
 * <ul>
 *   <li>Table: ALTBANK.CHEQUE_OPPO</li>
 *   <li>Primary key: CODAGE, REFDETAIL ({@link ChequeOppositionId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ChequeOppositionDto (base table)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface ChequeOppositionRepository extends JpaRepository<ChequeOpposition, ChequeOppositionId> {

    /** Oppositions that concern one cheque. */
    List<ChequeOpposition> findByNumchqAndCodbnk(String numchq, String codbnk);

    /** Oppositions that concern one cheque book. */
    List<ChequeOpposition> findByRefchr(String refchr);
}
