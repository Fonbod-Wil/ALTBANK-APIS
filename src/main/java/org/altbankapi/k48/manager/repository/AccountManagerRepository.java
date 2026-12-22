package org.altbankapi.k48.manager.repository;


import org.altbankapi.k48.manager.entity.AccountManager;
import org.altbankapi.k48.manager.repository.spec.AccountManagerSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link AccountManager}: account managers (GESTIONNAIRE).
 *
 * <ul>
 *   <li>Table: ALTBANK.GESTIONNAIRE</li>
 *   <li>Primary key: CODGEST (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: ManagerDto</li>
 *   <li>Filtering: {@link AccountManagerSpecifications}</li>
 * </ul>
 */
@Repository
public interface AccountManagerRepository extends JpaRepository<AccountManager, String> {

    /** Account managers of a branch. */
    List<AccountManager> findByCodageOrderByNomAsc(String codage);
}
