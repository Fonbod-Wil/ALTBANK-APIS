package org.altbankapi.k48.termdeposit.repository;


import org.altbankapi.k48.termdeposit.entity.TermDepositType;
import org.altbankapi.k48.termdeposit.entity.id.TermDepositTypeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link TermDepositType}: term deposit types (parameter table).
 *
 * <ul>
 *   <li>Table: ALTBANK.TYPE_DAT</li>
 *   <li>Primary key: CODTDAT, CODAGE ({@link TermDepositTypeId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: TermDepositDto (labels)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface TermDepositTypeRepository extends JpaRepository<TermDepositType, TermDepositTypeId> {

    /** Term deposit types of a branch. */
    List<TermDepositType> findByCodageOrderByCodtdatAsc(String codage);
}
