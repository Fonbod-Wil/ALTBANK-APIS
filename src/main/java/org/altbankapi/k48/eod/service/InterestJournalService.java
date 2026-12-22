package org.altbankapi.k48.eod.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.eod.dto.request.InterestJournalFilter;
import org.altbankapi.k48.eod.dto.response.InterestJournalDto;
import org.altbankapi.k48.eod.mapper.EodMapper;
import org.altbankapi.k48.eod.repository.InterestJournalHistoryRepository;
import org.altbankapi.k48.eod.repository.InterestJournalRepository;
import org.altbankapi.k48.eod.repository.spec.InterestJournalSpecifications;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Interest journal of accounts (JOURNAL_INTERET) and its archived periods (HIST_JOURNAL_INTERET). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InterestJournalService {

    private final InterestJournalRepository journal;
    private final InterestJournalHistoryRepository history;

    /** Filtered, paged interest journal (branch, account, currency, accounting-date range; all optional). */
    public PageResponse<InterestJournalDto> searchInterestJournal(InterestJournalFilter filter, Pageable pageable) {
        return PageResponse.of(journal.findAll(InterestJournalSpecifications.from(filter), pageable),
                EodMapper::toInterestJournalDto);
    }

    /** Archived interest journal of one account for one closing period, in accounting-date order. */
    public List<InterestJournalDto> getPeriodHistory(String accountNumber, String currencyCode, String branchCode,
                                                     String periodReference) {
        return history.findByNumcpteAndCoddevAndCodageAndRefPeriodeOrderByDtecomptableAsc(
                        Keys.require(accountNumber, "accountNumber"),
                        Keys.require(currencyCode, "currencyCode"),
                        Keys.require(branchCode, "branchCode"),
                        Keys.require(periodReference, "periodReference"))
                .stream().map(EodMapper::toInterestJournalDto).toList();
    }
}
