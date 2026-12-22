package org.altbankapi.k48.account.repository;


import org.altbankapi.k48.account.entity.Account;
import org.altbankapi.k48.account.entity.id.AccountId;
import org.altbankapi.k48.account.repository.spec.AccountSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Account}: customer accounts (comptes).
 *
 * <ul>
 *   <li>Table: ALTBANK.COMPTES</li>
 *   <li>Primary key: NUMCPTE, CODDEV, CODAGE ({@link AccountId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: AccountDto, AccountSummaryDto, BalanceDto, StatementDto</li>
 *   <li>Filtering: {@link AccountSpecifications}</li>
 * </ul>
 */
@Repository
public interface AccountRepository extends JpaRepository<Account, AccountId> {

    /** Every row carrying this account number: one NUMCPTE can exist in several currencies and branches. */
    List<Account> findByNumcpte(String numcpte);

    /** All accounts of one customer (COMPTES.CODMUT). A customer holds a bounded number of accounts. */
    List<Account> findByCodmutOrderByNumcpteAsc(String codmut);

    /** Accounts managed by one account manager (COMPTES.CODGEST), paged. */
    Page<Account> findByCodgest(String codgest, Pageable pageable);

    /** True when the account number exists in at least one currency/branch. */
    boolean existsByNumcpte(String numcpte);
}
