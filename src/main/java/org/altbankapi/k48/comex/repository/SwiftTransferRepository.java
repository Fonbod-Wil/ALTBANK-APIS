package org.altbankapi.k48.comex.repository;


import org.altbankapi.k48.comex.entity.SwiftTransfer;
import org.altbankapi.k48.comex.repository.spec.SwiftTransferSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository for {@link SwiftTransfer}: SWIFT transfer data of e-banking operations.
 *
 * <ul>
 *   <li>Table: ALTBANK.BQ_EBK_OPE_SWIFT_TRANSFER</li>
 *   <li>Primary key: OPERATION_ID (BigDecimal)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: SwiftMessageDto</li>
 *   <li>Filtering: {@link SwiftTransferSpecifications}</li>
 * </ul>
 */
@Repository
public interface SwiftTransferRepository extends JpaRepository<SwiftTransfer, BigDecimal> {

    /** SWIFT transfers to one beneficiary IBAN. */
    List<SwiftTransfer> findByBenefIban(String benefIban);
}
