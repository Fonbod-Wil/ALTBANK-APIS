package org.altbankapi.k48.account.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.account.dto.request.MovementFilter;
import org.altbankapi.k48.account.dto.response.MovementDto;
import org.altbankapi.k48.account.dto.response.StatementDto;
import org.altbankapi.k48.account.entity.Account;
import org.altbankapi.k48.account.entity.LedgerEntry;
import org.altbankapi.k48.account.mapper.AccountMapper;
import org.altbankapi.k48.account.repository.LedgerEntryRepository;
import org.altbankapi.k48.account.repository.spec.LedgerEntrySpecifications;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.BusinessRuleException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Movements and statements of one account, both read from the ledger (HISTORIQUE).
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StatementService {

    /** A statement is returned in one piece; a longer period must be requested in smaller slices. */
    static final int MAX_STATEMENT_LINES = 5_000;

    private static final LocalDateTime LEDGER_ORIGIN = LocalDate.of(1900, 1, 1).atStartOfDay();
    private static final Sort CHRONOLOGICAL = Sort.by(Sort.Order.asc("dteecriture"), Sort.Order.asc("numordre"));

    private final AccountService accountService;
    private final LedgerEntryRepository ledger;

    /** Movements of an account over an inclusive day range, paged (sort comes from the pageable). */
    public PageResponse<MovementDto> getMovements(String accountNumber, String currencyCode, String branchCode,
                                                  MovementFilter filter, Pageable pageable) {
        Account account = accountService.requireAccount(accountNumber, currencyCode, branchCode);
        Keys.require(filter, "period");
        Keys.requirePeriod(filter.getFrom(), filter.getTo());
        return PageResponse.of(
                ledger.findAll(forAccount(account, filter), pageable),
                AccountMapper::toMovementDto);
    }

    /**
     * Statement of an account for a period: opening balance (ledger sum before {@code from}),
     * chronological movements with a running balance, period totals and closing balance.
     * Credits increase the balance, debits decrease it.
     */
    public StatementDto getStatement(String accountNumber, String currencyCode, String branchCode,
                                     MovementFilter filter) {
        Account account = accountService.requireAccount(accountNumber, currencyCode, branchCode);
        Keys.require(filter, "period");
        Keys.requirePeriod(filter.getFrom(), filter.getTo());

        Specification<LedgerEntry> spec = forAccount(account, filter);
        long lines = ledger.count(spec);
        if (lines > MAX_STATEMENT_LINES) {
            throw new BusinessRuleException("The period holds " + lines + " movements; a statement is limited to "
                    + MAX_STATEMENT_LINES + ". Request a shorter period or page through /movements.");
        }

        LocalDateTime periodStart = filter.getFrom().atStartOfDay();
        BigDecimal opening = ledger.totalCredit(account.getNumcpte(), account.getCoddev(), account.getCodage(), LEDGER_ORIGIN, periodStart)
                .subtract(ledger.totalDebit(account.getNumcpte(), account.getCoddev(), account.getCodage(), LEDGER_ORIGIN, periodStart));

        List<LedgerEntry> entries = ledger.findAll(spec, CHRONOLOGICAL);
        List<MovementDto> movements = new ArrayList<>(entries.size());
        BigDecimal running = opening;
        BigDecimal debits = BigDecimal.ZERO;
        BigDecimal credits = BigDecimal.ZERO;
        for (LedgerEntry entry : entries) {
            BigDecimal debit = nz(entry.getMontantDebit());
            BigDecimal credit = nz(entry.getMontantCredit());
            debits = debits.add(debit);
            credits = credits.add(credit);
            running = running.add(credit).subtract(debit);
            MovementDto movement = AccountMapper.toMovementDto(entry);
            movement.setRunningBalance(running);
            movements.add(movement);
        }

        StatementDto statement = AccountMapper.toStatementDto(account);
        statement.setFrom(filter.getFrom());
        statement.setTo(filter.getTo());
        statement.setOpeningBalance(opening);
        statement.setTotalDebits(debits);
        statement.setTotalCredits(credits);
        statement.setClosingBalance(running);
        statement.setMovements(movements);
        return statement;
    }

    private static Specification<LedgerEntry> forAccount(Account account, MovementFilter filter) {
        return LedgerEntrySpecifications.forAccount(account.getNumcpte(), account.getCoddev(), account.getCodage(), filter);
    }

    private static BigDecimal nz(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }
}
