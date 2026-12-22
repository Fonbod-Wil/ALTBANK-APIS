package org.altbankapi.k48.moneyservice.repository;


import org.altbankapi.k48.moneyservice.entity.MoneyGramOperation;
import org.altbankapi.k48.moneyservice.entity.id.MoneyGramOperationId;
import org.altbankapi.k48.moneyservice.repository.spec.MoneyGramOperationSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link MoneyGramOperation}: MoneyGram operations.
 *
 * <ul>
 *   <li>Table: ALTBANK.OPERATION_MONEYGRAM</li>
 *   <li>Primary key: REFOPEMNG, CODAGE ({@link MoneyGramOperationId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: MoneyGramTxDto</li>
 *   <li>Filtering: {@link MoneyGramOperationSpecifications}</li>
 * </ul>
 */
@Repository
public interface MoneyGramOperationRepository extends JpaRepository<MoneyGramOperation, MoneyGramOperationId> {
}
