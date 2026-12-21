package org.altbankapi.k48.loan.repository;


import org.altbankapi.k48.loan.entity.LoanInstallment;
import org.altbankapi.k48.loan.entity.id.LoanInstallmentId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository for {@link LoanInstallment}: loan instalments (ECHEANCE).
 *
 * <ul>
 *   <li>Table: ALTBANK.ECHEANCE</li>
 *   <li>Primary key: CODECH, CODAGE ({@link LoanInstallmentId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: InstallmentDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface LoanInstallmentRepository extends JpaRepository<LoanInstallment, LoanInstallmentId> {

    /** Instalments of one amendment (one schedule). */
    List<LoanInstallment> findByRefaveAndCodageOrderByDteechAsc(BigDecimal refave, String codage);

    /**
     * Every instalment of one loan across all of its amendments, in due-date order. Instalments hang off the
     * amendment (REFAVE), not off the loan, so the loan is resolved through AVENANT.REFCRED.
     */
    @Query("""
            select i from LoanInstallment i
             where i.codage = :codage
               and i.refave in (select a.refave from LoanAmendment a
                                 where a.refcred = :refcred and a.codage = :codage)
             order by i.dteech asc, i.numordre asc
            """)
    List<LoanInstallment> findByLoan(@Param("refcred") String refcred, @Param("codage") String codage);
}
