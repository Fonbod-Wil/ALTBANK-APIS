package org.altbankapi.k48.transfer.repository;


import org.altbankapi.k48.transfer.entity.MultiLegTransferDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository for {@link MultiLegTransferDetail}: multi-leg transfer legs (BQ_DB_VIR_DETAIL).
 *
 * <ul>
 *   <li>Table: ALTBANK.BQ_DB_VIR_DETAIL</li>
 *   <li>Primary key: ID (BigDecimal)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: MultiLegTransferLegDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface MultiLegTransferDetailRepository extends JpaRepository<MultiLegTransferDetail, BigDecimal> {

    /** Legs of one multi-leg transfer. */
    List<MultiLegTransferDetail> findByVirMultIdOrderByIdAsc(BigDecimal virMultId);
}
