package org.altbankapi.k48.cash.repository;


import org.altbankapi.k48.cash.entity.InterCashTransfer;
import org.altbankapi.k48.cash.entity.id.InterCashTransferId;
import org.altbankapi.k48.cash.repository.spec.InterCashTransferSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link InterCashTransfer}: transfers between cash desks (trans_intercaisse).
 *
 * <ul>
 *   <li>Table: ALTBANK.TRANS_INTERCAISSE</li>
 *   <li>Primary key: REF_TRANS, CODAGE ({@link InterCashTransferId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: InterCashTransferDto</li>
 *   <li>Filtering: {@link InterCashTransferSpecifications}</li>
 * </ul>
 */
@Repository
public interface InterCashTransferRepository extends JpaRepository<InterCashTransfer, InterCashTransferId> {
}
