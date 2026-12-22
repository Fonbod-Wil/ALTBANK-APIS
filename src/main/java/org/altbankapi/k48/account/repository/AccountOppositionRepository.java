package org.altbankapi.k48.account.repository;


import org.altbankapi.k48.account.entity.AccountOpposition;
import org.altbankapi.k48.account.entity.id.AccountOppositionId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link AccountOpposition}: oppositions (blocks) placed on an account.
 *
 * <ul>
 *   <li>Table: ALTBANK.OPPO_CPTE</li>
 *   <li>Primary key: CODAGE, REFOPPOCPTE ({@link AccountOppositionId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: OppositionDto (account side)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface AccountOppositionRepository extends JpaRepository<AccountOpposition, AccountOppositionId> {

    /** Oppositions of one account, most recent first. */
    List<AccountOpposition> findByNumcpteAndCoddevAndCodageOrderByDteoppocpteDesc(String numcpte, String coddev, String codage);
}

