package org.altbankapi.k48.manager.repository;


import org.altbankapi.k48.manager.entity.AccountManagerPower;
import org.altbankapi.k48.manager.entity.id.AccountManagerPowerId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link AccountManagerPower}: approval powers of account managers (POUVOIRGESTIONNAIRE).
 *
 * <ul>
 *   <li>Table: ALTBANK.POUVOIRGESTIONNAIRE</li>
 *   <li>Primary key: CODAGE, CODGEST ({@link AccountManagerPowerId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ManagerDto (limits)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface AccountManagerPowerRepository extends JpaRepository<AccountManagerPower, AccountManagerPowerId> {

    /** Powers of one account manager (one row per branch/currency). */
    List<AccountManagerPower> findByCodgest(String codgest);
}
