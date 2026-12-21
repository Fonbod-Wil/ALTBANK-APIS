package org.altbankapi.k48.comex.repository;


import org.altbankapi.k48.comex.entity.FreeBillSettlement;
import org.altbankapi.k48.comex.entity.id.FreeBillSettlementId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link FreeBillSettlement}: settlements of free bills.
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLECHREGEFFETLIBRE</li>
 *   <li>Primary key: REFREGEFF, CODAGE ({@link FreeBillSettlementId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: BillDto (settlements)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface FreeBillSettlementRepository extends JpaRepository<FreeBillSettlement, FreeBillSettlementId> {

    /** Settlements recorded against one free bill. */
    List<FreeBillSettlement> findByRefeffAndCodage(String refeff, String codage);
}
