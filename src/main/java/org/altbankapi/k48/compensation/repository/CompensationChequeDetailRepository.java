package org.altbankapi.k48.compensation.repository;


import org.altbankapi.k48.compensation.entity.CompensationChequeDetail;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository for {@link CompensationChequeDetail}: clearing cheque lines (CPENS_CHEQUEDETAIL).
 *
 * <ul>
 *   <li>Table: ALTBANK.CPENS_CHEQUEDETAIL</li>
 *   <li>Primary key: IDCHQDETAIL (BigDecimal)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: CompensationItemDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface CompensationChequeDetailRepository extends JpaRepository<CompensationChequeDetail, BigDecimal> {

    /** Lines of one batch. */
    List<CompensationChequeDetail> findByIdchqglobalOrderByNumerochequeAsc(BigDecimal idchqglobal);

    /** Lines of one branch, paged. */
    Page<CompensationChequeDetail> findByCodage(String codage, Pageable pageable);

    /** Lines in a given line state (ETATLGN), paged. */
    Page<CompensationChequeDetail> findByEtatlgn(String etatlgn, Pageable pageable);
}
