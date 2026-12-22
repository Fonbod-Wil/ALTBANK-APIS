package org.altbankapi.k48.eod.repository;


import org.altbankapi.k48.eod.entity.InterestJournal;
import org.altbankapi.k48.eod.entity.id.InterestJournalId;
import org.altbankapi.k48.eod.repository.spec.InterestJournalSpecifications;
import org.altbankapi.k48.common.dto.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for {@link InterestJournal}: interest journal (JOURNAL_INTERET).
 *
 * <ul>
 *   <li>Table: ALTBANK.JOURNAL_INTERET</li>
 *   <li>Primary key: NUMCPTE, CODAGE, CODDEV, CODOPE, DTECOMPTABLE ({@link InterestJournalId})</li>
 *   <li>Access: read-only</li>
 *   <li>Serves: InterestJournalDto</li>
 *   <li>Filtering: {@link InterestJournalSpecifications}</li>
 * </ul>
 */
@Repository
public interface InterestJournalRepository extends JpaRepository<InterestJournal, InterestJournalId> {
}
