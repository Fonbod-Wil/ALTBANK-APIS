package org.altbankapi.k48.eod.repository;


import org.altbankapi.k48.eod.entity.AccountClosingCondition;
import org.altbankapi.k48.eod.entity.id.AccountClosingConditionId;
import org.altbankapi.k48.eod.repository.spec.AccountClosingConditionSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link AccountClosingCondition}: closing conditions attached to accounts.
 *
 * <ul>
 *   <li>Table: ALTBANK.COND_ARRETE_COMPTE</li>
 *   <li>Primary key: CODAGE, REFCONDARRETE, NUMCPTE, CODDEV ({@link AccountClosingConditionId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: AccountClosureDto</li>
 *   <li>Filtering: {@link AccountClosingConditionSpecifications}</li>
 * </ul>
 */
@Repository
public interface AccountClosingConditionRepository extends JpaRepository<AccountClosingCondition, AccountClosingConditionId> {

    /** Closing conditions of one account. */
    List<AccountClosingCondition> findByNumcpteAndCoddevAndCodage(String numcpte, String coddev, String codage);
}
