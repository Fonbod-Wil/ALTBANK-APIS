package org.altbankapi.k48.moneyservice.repository;


import org.altbankapi.k48.moneyservice.entity.FlashCash;
import org.altbankapi.k48.moneyservice.entity.id.FlashCashId;
import org.altbankapi.k48.moneyservice.repository.spec.FlashCashSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link FlashCash}: Flash Cash vouchers.
 *
 * <ul>
 *   <li>Table: ALTBANK.FLASH_CASH</li>
 *   <li>Primary key: NUMFC, REFTYPEFC, COUPFC ({@link FlashCashId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: FlashCashTxDto</li>
 *   <li>Filtering: {@link FlashCashSpecifications}</li>
 * </ul>
 */
@Repository
public interface FlashCashRepository extends JpaRepository<FlashCash, FlashCashId> {

    /** A Flash Cash voucher number (all voucher types and coupons). */
    List<FlashCash> findByNumfc(String numfc);
}
