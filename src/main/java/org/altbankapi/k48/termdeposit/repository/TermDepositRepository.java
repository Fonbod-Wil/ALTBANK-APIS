package org.altbankapi.k48.termdeposit.repository;


import org.altbankapi.k48.termdeposit.entity.TermDeposit;
import org.altbankapi.k48.termdeposit.entity.id.TermDepositId;
import org.altbankapi.k48.termdeposit.repository.spec.TermDepositSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link TermDeposit}: term deposits (DAT).
 *
 * <ul>
 *   <li>Table: ALTBANK.DAT</li>
 *   <li>Primary key: NUMDAT, CODAGE ({@link TermDepositId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: TermDepositDto</li>
 *   <li>Filtering: {@link TermDepositSpecifications}</li>
 * </ul>
 */
@Repository
public interface TermDepositRepository extends JpaRepository<TermDeposit, TermDepositId> {

    /** Term deposits of one customer, latest first. */
    List<TermDeposit> findByCodclientOrderByDteexecdatDesc(String codclient);
}
