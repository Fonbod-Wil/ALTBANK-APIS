package org.altbankapi.k48.eod.repository;


import org.altbankapi.k48.eod.entity.InterestJournalHistory;
import org.altbankapi.k48.eod.entity.id.InterestJournalHistoryId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for {@link InterestJournalHistory}: archived interest journal per closing period.
 *
 * <ul>
 *   <li>Table: ALTBANK.HIST_JOURNAL_INTERET</li>
 *   <li>Primary key: NUMCPTE, CODAGE, CODDEV, REF_PERIODE, CODOPE, DTECOMPTABLE ({@link InterestJournalHistoryId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: InterestJournalDto (history)</li>
 *   <li>Filtering: by key and the finders below</li>
 * </ul>
 */
@Repository
public interface InterestJournalHistoryRepository extends JpaRepository<InterestJournalHistory, InterestJournalHistoryId> {

    /** Archived interest lines of one account for one closing period. */
    List<InterestJournalHistory> findByNumcpteAndCoddevAndCodageAndRefPeriodeOrderByDtecomptableAsc(String numcpte, String coddev, String codage, String refPeriode);
}
