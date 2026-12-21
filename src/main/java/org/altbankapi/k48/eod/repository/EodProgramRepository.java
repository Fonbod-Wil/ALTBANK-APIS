package org.altbankapi.k48.eod.repository;


import org.altbankapi.k48.eod.entity.EodProgram;
import org.altbankapi.k48.eod.entity.id.EodProgramId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link EodProgram}: end-of-day programs (PROG_FIN_JOURNEE).
 *
 * <ul>
 *   <li>Table: ALTBANK.PROG_FIN_JOURNEE</li>
 *   <li>Primary key: REFPROG, CODAGE ({@link EodProgramId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: EodProgramDto</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface EodProgramRepository extends JpaRepository<EodProgram, EodProgramId> {

    /** End-of-day programs of a branch. */
    List<EodProgram> findByCodageOrderByLibprogAsc(String codage);
}
