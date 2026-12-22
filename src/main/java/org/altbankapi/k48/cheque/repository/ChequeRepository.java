package org.altbankapi.k48.cheque.repository;


import org.altbankapi.k48.cheque.entity.Cheque;
import org.altbankapi.k48.cheque.entity.id.ChequeId;
import org.altbankapi.k48.cheque.repository.spec.ChequeSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Cheque}: individual cheques.
 *
 * <ul>
 *   <li>Table: ALTBANK.CHEQUE</li>
 *   <li>Primary key: NUMCHQ, CODBNK ({@link ChequeId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ChequeDto</li>
 *   <li>Filtering: {@link ChequeSpecifications}</li>
 * </ul>
 */
@Repository
public interface ChequeRepository extends JpaRepository<Cheque, ChequeId> {

    /** A cheque number across all banks (the key is cheque number plus bank code). */
    List<Cheque> findByNumchq(String numchq);

    /** The cheques of one cheque book (REFCHR). */
    List<Cheque> findByRefchrOrderByNumchqAsc(String refchr);

    /** Cheques drawn on one account (NUMCPTECHQ), paged. */
    Page<Cheque> findByNumcptechq(String numcptechq, Pageable pageable);
}
