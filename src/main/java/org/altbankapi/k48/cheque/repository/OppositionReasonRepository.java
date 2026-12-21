package org.altbankapi.k48.cheque.repository;


import org.altbankapi.k48.cheque.entity.OppositionReason;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link OppositionReason}: opposition reasons (parameter table).
 *
 * <ul>
 *   <li>Table: ALTBANK.MOTIF_OPPOSITION</li>
 *   <li>Primary key: CODMOTIFOPP (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ChequeOppositionDto (labels)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface OppositionReasonRepository extends JpaRepository<OppositionReason, String> {

    /** All opposition reasons (small parameter table). */
    List<OppositionReason> findAllByOrderByCodmotifoppAsc();
}
