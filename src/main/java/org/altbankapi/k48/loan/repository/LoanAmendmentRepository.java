package org.altbankapi.k48.loan.repository;


import org.altbankapi.k48.loan.entity.LoanAmendment;
import org.altbankapi.k48.loan.entity.id.LoanAmendmentId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for {@link LoanAmendment}: loan amendments (AVENANT): each carries its own repayment schedule.
 *
 * <ul>
 *   <li>Table: ALTBANK.AVENANT</li>
 *   <li>Primary key: REFAVE, CODAGE ({@link LoanAmendmentId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: LoanDto (schedule header)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface LoanAmendmentRepository extends JpaRepository<LoanAmendment, LoanAmendmentId> {

    /** Amendments of one loan, oldest first. */
    List<LoanAmendment> findByRefcredAndCodageOrderByDtecreationAsc(String refcred, String codage);

    /** The latest amendment of one loan (the schedule in force). */
    Optional<LoanAmendment> findFirstByRefcredAndCodageOrderByDtecreationDesc(String refcred, String codage);
}
