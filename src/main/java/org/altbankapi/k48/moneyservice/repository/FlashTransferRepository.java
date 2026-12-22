package org.altbankapi.k48.moneyservice.repository;


import org.altbankapi.k48.moneyservice.entity.FlashTransfer;
import org.altbankapi.k48.moneyservice.repository.spec.FlashTransferSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository for {@link FlashTransfer}: Flash transfers (BQ_DB_FLASH_TRANSFERT).
 *
 * <ul>
 *   <li>Table: ALTBANK.BQ_DB_FLASH_TRANSFERT</li>
 *   <li>Primary key: TRANS_ID (BigDecimal)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: FlashTransferDto</li>
 *   <li>Filtering: {@link FlashTransferSpecifications}</li>
 * </ul>
 */
@Repository
public interface FlashTransferRepository extends JpaRepository<FlashTransfer, BigDecimal> {

    /** Flash transfers of one reference number. */
    List<FlashTransfer> findByReferenceNumber(String referenceNumber);
}
