package org.altbankapi.k48.loan.repository;


import org.altbankapi.k48.loan.entity.Loan;
import org.altbankapi.k48.loan.entity.id.LoanId;
import org.altbankapi.k48.loan.repository.spec.LoanSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Loan}: loans (CREDIT).
 *
 * <ul>
 *   <li>Table: ALTBANK.CREDIT</li>
 *   <li>Primary key: REFCRED, CODAGE ({@link LoanId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: LoanDto, LoanSummaryDto</li>
 *   <li>Filtering: {@link LoanSpecifications}</li>
 * </ul>
 */
@Repository
public interface LoanRepository extends JpaRepository<Loan, LoanId> {

    /** Loans of one customer (CODMUT), latest first. */
    List<Loan> findByCodmutOrderByDteaccDesc(String codmut);
}
