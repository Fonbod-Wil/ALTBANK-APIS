package org.altbankapi.k48.cash.repository;


import org.altbankapi.k48.cash.entity.CashOperation;
import org.altbankapi.k48.cash.entity.id.CashOperationId;
import org.altbankapi.k48.cash.repository.spec.CashOperationSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

/**
 * Repository for {@link CashOperation}: cash operations (operations_caisses).
 *
 * <ul>
 *   <li>Table: ALTBANK.OPERATIONS_CAISSES</li>
 *   <li>Primary key: CODOPE, CODAGE, DTEJOUR ({@link CashOperationId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CashOperationDto, CashJournalDto</li>
 *   <li>Filtering: {@link CashOperationSpecifications}</li>
 * </ul>
 */
@Repository
public interface CashOperationRepository extends JpaRepository<CashOperation, CashOperationId> {

    /** Journal of one cash desk for one business day (DTEJOUR, pass midnight), paged. */
    Page<CashOperation> findByCodcaisAndCodageAndDtejour(String codcais, String codage, LocalDateTime dtejour, Pageable pageable);
}
