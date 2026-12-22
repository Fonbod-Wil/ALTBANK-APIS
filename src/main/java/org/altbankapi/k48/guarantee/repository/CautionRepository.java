package org.altbankapi.k48.guarantee.repository;


import org.altbankapi.k48.guarantee.entity.Caution;
import org.altbankapi.k48.guarantee.entity.id.CautionId;
import org.altbankapi.k48.guarantee.repository.spec.CautionSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Caution}: cautions / bank guarantees issued (TBLCAUTION).
 *
 * <ul>
 *   <li>Table: ALTBANK.TBLCAUTION</li>
 *   <li>Primary key: NUMCAUTION, CODAGE ({@link CautionId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CautionDto</li>
 *   <li>Filtering: {@link CautionSpecifications}</li>
 * </ul>
 */
@Repository
public interface CautionRepository extends JpaRepository<Caution, CautionId> {

    /** Cautions of one customer (CODCLT), latest first. */
    List<Caution> findByCodcltOrderByDtecautionDesc(String codclt);

    /** Cautions linked to one account. */
    List<Caution> findByNumcpteOrderByDtecautionDesc(String numcpte);
}
