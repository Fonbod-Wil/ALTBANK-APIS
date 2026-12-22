package org.altbankapi.k48.loan.repository;


import org.altbankapi.k48.loan.entity.Overdraft;
import org.altbankapi.k48.loan.entity.id.OverdraftId;
import org.altbankapi.k48.loan.repository.spec.OverdraftSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Overdraft}: authorised overdrafts (DECOUVERT).
 *
 * <ul>
 *   <li>Table: ALTBANK.DECOUVERT</li>
 *   <li>Primary key: REFDEC, CODAGE ({@link OverdraftId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: OverdraftDto</li>
 *   <li>Filtering: {@link OverdraftSpecifications}</li>
 * </ul>
 */
@Repository
public interface OverdraftRepository extends JpaRepository<Overdraft, OverdraftId> {

    /** Overdrafts of one account, latest first. */
    List<Overdraft> findByNumcpteAndCoddevAndCodageOrderByDtedecDesc(String numcpte, String coddev, String codage);
}
