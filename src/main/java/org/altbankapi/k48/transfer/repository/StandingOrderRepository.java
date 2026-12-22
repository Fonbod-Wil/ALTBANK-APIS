package org.altbankapi.k48.transfer.repository;


import org.altbankapi.k48.transfer.entity.StandingOrder;
import org.altbankapi.k48.transfer.entity.id.StandingOrderId;
import org.altbankapi.k48.transfer.repository.spec.StandingOrderSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link StandingOrder}: standing orders (VIREMENT_PERMANENT).
 *
 * <ul>
 *   <li>Table: ALTBANK.VIREMENT_PERMANENT</li>
 *   <li>Primary key: REFVIR, CODAGE ({@link StandingOrderId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: StandingOrderDto</li>
 *   <li>Filtering: {@link StandingOrderSpecifications}</li>
 * </ul>
 */
@Repository
public interface StandingOrderRepository extends JpaRepository<StandingOrder, StandingOrderId> {
}
