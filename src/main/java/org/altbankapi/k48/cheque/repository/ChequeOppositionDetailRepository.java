package org.altbankapi.k48.cheque.repository;


import org.altbankapi.k48.cheque.entity.ChequeOppositionDetail;
import org.altbankapi.k48.cheque.entity.id.ChequeOppositionDetailId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link ChequeOppositionDetail}: detail lines of cheque oppositions (series ranges).
 *
 * <ul>
 *   <li>Table: ALTBANK.DETAIL_CHEQUE_OPPO</li>
 *   <li>Primary key: CODAGE, REFDETAIL ({@link ChequeOppositionDetailId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ChequeOppositionDto (detail)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface ChequeOppositionDetailRepository extends JpaRepository<ChequeOppositionDetail, ChequeOppositionDetailId> {

    /** Opposition lines of one cheque book. */
    List<ChequeOppositionDetail> findByRefchr(String refchr);
}
