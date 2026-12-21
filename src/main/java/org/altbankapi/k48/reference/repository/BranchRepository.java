package org.altbankapi.k48.reference.repository;


import org.altbankapi.k48.reference.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link Branch}: branches (AGENCE).
 *
 * <ul>
 *   <li>Table: ALTBANK.AGENCE</li>
 *   <li>Primary key: CODAGE (String)</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: BranchDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface BranchRepository extends JpaRepository<Branch, String> {

    /** All branches (small reference table). */
    List<Branch> findAllByOrderByCodageAsc();

    /** Branches in a given state (ETATAGE). */
    List<Branch> findByEtatageOrderByCodageAsc(String etatage);

    /** Branches of one bank code. */
    List<Branch> findByCodbnkOrderByCodageAsc(String codbnk);
}
