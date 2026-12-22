package org.altbankapi.k48.moneyservice.repository;


import org.altbankapi.k48.moneyservice.entity.FlashCashCustoms;
import org.altbankapi.k48.moneyservice.repository.spec.FlashCashCustomsSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link FlashCashCustoms}: Flash Cash customs vouchers (BK_FLASH_CASH_DOUANE).
 *
 * <ul>
 *   <li>Table: ALTBANK.BK_FLASH_CASH_DOUANE</li>
 *   <li>Primary key: NUMFCD (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: FlashCashDouaneDto</li>
 *   <li>Filtering: {@link FlashCashCustomsSpecifications}</li>
 * </ul>
 */
@Repository
public interface FlashCashCustomsRepository extends JpaRepository<FlashCashCustoms, String> {
}
