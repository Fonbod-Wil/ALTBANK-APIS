package org.altbankapi.k48.transfer.repository;


import org.altbankapi.k48.transfer.entity.MultiLegTransfer;
import org.altbankapi.k48.transfer.repository.spec.MultiLegTransferSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

/**
 * Repository for {@link MultiLegTransfer}: multi-leg transfer headers (BQ_DB_VIR).
 *
 * <ul>
 *   <li>Table: ALTBANK.BQ_DB_VIR</li>
 *   <li>Primary key: TRANS_ID (BigDecimal)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: MultiLegTransferDto</li>
 *   <li>Filtering: {@link MultiLegTransferSpecifications}</li>
 * </ul>
 */
@Repository
public interface MultiLegTransferRepository extends JpaRepository<MultiLegTransfer, BigDecimal> {
}
