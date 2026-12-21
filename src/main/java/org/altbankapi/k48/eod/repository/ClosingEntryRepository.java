package org.altbankapi.k48.eod.repository;


import org.altbankapi.k48.eod.entity.ClosingEntry;
import org.altbankapi.k48.eod.entity.id.ClosingEntryId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link ClosingEntry}: closing accounting entries (HIST_ECRIT_ARRETE).
 *
 * <ul>
 *   <li>Table: ALTBANK.HIST_ECRIT_ARRETE</li>
 *   <li>Primary key: CODOPE, CODAGE, DTE_COMPTABLE, NUMORDRE ({@link ClosingEntryId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: support (no DTO yet)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface ClosingEntryRepository extends JpaRepository<ClosingEntry, ClosingEntryId> {

    /** Closing entries of one account, latest first, paged. */
    Page<ClosingEntry> findByNumcpteAndCoddevAndCodageOrderByDteComptableDesc(String numcpte, String coddev, String codage, Pageable pageable);
}
