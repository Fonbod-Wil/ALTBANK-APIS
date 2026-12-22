package org.altbankapi.k48.account.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.account.dto.response.BalanceDto;
import org.altbankapi.k48.account.entity.Account;
import org.altbankapi.k48.account.mapper.AccountMapper;
import org.altbankapi.k48.account.repository.LedgerEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Balance of one account: the stored balances of COMPTES plus the derived available balance and,
 * on request, the historical balance rebuilt from the ledger (HISTORIQUE).
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BalanceService {

    /** Lower bound used to sum the whole ledger of an account. */
    private static final LocalDateTime LEDGER_ORIGIN = LocalDate.of(1900, 1, 1).atStartOfDay();

    private final AccountService accountService;
    private final LedgerEntryRepository ledger;

    /** Current balances, without the historical figure. */
    public BalanceDto getBalance(String accountNumber, String currencyCode, String branchCode) {
        return getBalance(accountNumber, currencyCode, branchCode, null);
    }

    /**
     * Balances of an account. When {@code asOfDate} is given, {@code historicalBalance} is
     * SUM(credits - debits) of every ledger line dated up to and including that day; otherwise it is
     * left null (the ledger sum is not free on a large account) and {@code asOfDate} is today.
     */
    public BalanceDto getBalance(String accountNumber, String currencyCode, String branchCode, LocalDate asOfDate) {
        Account account = accountService.requireAccount(accountNumber, currencyCode, branchCode);
        BalanceDto dto = AccountMapper.toBalanceDto(account);

        BigDecimal minimum = minimumBalance(account);
        dto.setMinimumBalance(minimum);
        dto.setAvailableBalance(availableBalance(account, minimum));

        if (asOfDate == null) {
            dto.setAsOfDate(LocalDate.now());
        } else {
            dto.setAsOfDate(asOfDate);
            LocalDateTime upTo = asOfDate.plusDays(1).atStartOfDay();
            BigDecimal credits = ledger.totalCredit(account.getNumcpte(), account.getCoddev(), account.getCodage(), LEDGER_ORIGIN, upTo);
            BigDecimal debits = ledger.totalDebit(account.getNumcpte(), account.getCoddev(), account.getCodage(), LEDGER_ORIGIN, upTo);
            dto.setHistoricalBalance(credits.subtract(debits));
        }
        return dto;
    }

    /**
     * Available balance = daily balance + authorised overdraft - reserved amount - minimum balance.
     * Null amounts count as zero.
     */
    static BigDecimal availableBalance(Account account, BigDecimal minimumBalance) {
        return nz(account.getSoldeJournalier())
                .add(nz(account.getMontDecouvert()))
                .subtract(nz(account.getMontantReserve()))
                .subtract(nz(minimumBalance));
    }

    /**
     * Minimum balance to keep on the account. COMPTES has no such column (the legacy getAcctBalance
     * query takes it from another table), so this returns zero until that source is confirmed.
     * It is the single place to change once it is.
     */
    BigDecimal minimumBalance(Account account) {
        return BigDecimal.ZERO;
    }

    private static BigDecimal nz(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }
}
