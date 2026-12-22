package org.altbankapi.k48.comex.repository;


import org.altbankapi.k48.comex.entity.FreeBill;
import org.altbankapi.k48.comex.entity.id.FreeBillId;
import org.altbankapi.k48.comex.repository.spec.FreeBillSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link FreeBill}: free bills (effets libres).
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLEFFETLIBRE</li>
 *   <li>Primary key: REFEFF, CODAGE, NUMEFF ({@link FreeBillId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: BillDto</li>
 *   <li>Filtering: {@link FreeBillSpecifications}</li>
 * </ul>
 */
@Repository
public interface FreeBillRepository extends JpaRepository<FreeBill, FreeBillId> {

    /** Every instalment (NUMEFF) of one free bill reference. */
    List<FreeBill> findByRefeffAndCodage(String refeff, String codage);
}
