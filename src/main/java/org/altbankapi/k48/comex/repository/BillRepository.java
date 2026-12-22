package org.altbankapi.k48.comex.repository;


import org.altbankapi.k48.comex.entity.Bill;
import org.altbankapi.k48.comex.entity.id.BillId;
import org.altbankapi.k48.comex.repository.spec.BillSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Bill}: domiciled bills of exchange (effets).
 *
 * <ul>
 *   <li>Table: ALTBANK.EFFET</li>
 *   <li>Primary key: NUMDOMEFFET, CODAGE ({@link BillId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: BillDto</li>
 *   <li>Filtering: {@link BillSpecifications}</li>
 * </ul>
 */
@Repository
public interface BillRepository extends JpaRepository<Bill, BillId> {

    /** Bills drawn on one account (NUMCPTE_TIRE), latest first. */
    List<Bill> findByNumcpteTireOrderByDtesaisieDesc(String numcpteTire);
}
