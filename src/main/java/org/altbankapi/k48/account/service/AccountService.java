package org.altbankapi.k48.account.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.account.dto.request.AccountFilter;
import org.altbankapi.k48.account.dto.response.AccountDto;
import org.altbankapi.k48.account.dto.response.AccountSummaryDto;
import org.altbankapi.k48.account.entity.Account;
import org.altbankapi.k48.account.entity.id.AccountId;
import org.altbankapi.k48.account.mapper.AccountMapper;
import org.altbankapi.k48.account.repository.AccountRepository;
import org.altbankapi.k48.account.repository.spec.AccountSpecifications;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Read use cases on customer accounts (COMPTES).
 *
 * <p>An account is identified by the triple (account number, currency, branch): the same NUMCPTE
 * can exist in several currencies and branches, so every single-account method takes all three.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AccountService {

    private final AccountRepository accounts;

    /** One account by its full key. */
    public AccountDto getAccount(String accountNumber, String currencyCode, String branchCode) {
        return AccountMapper.toAccountDto(requireAccount(accountNumber, currencyCode, branchCode));
    }

    /** Filtered, paged account list (branch, currency, status, customer, product; all optional). */
    public PageResponse<AccountSummaryDto> searchAccounts(AccountFilter filter, Pageable pageable) {
        return PageResponse.of(accounts.findAll(AccountSpecifications.from(filter), pageable),
                AccountMapper::toAccountSummaryDto);
    }

    /** Every row carrying this account number (one per currency / branch). */
    public List<AccountDto> getAccountsByNumber(String accountNumber) {
        String number = Keys.require(accountNumber, "accountNumber");
        return accounts.findByNumcpte(number).stream().map(AccountMapper::toAccountDto).toList();
    }

    /** All accounts of one customer, ordered by account number. */
    public List<AccountSummaryDto> getCustomerAccounts(String customerCode) {
        String code = Keys.require(customerCode, "customerCode");
        return accounts.findByCodmutOrderByNumcpteAsc(code).stream().map(AccountMapper::toAccountSummaryDto).toList();
    }

    /** Accounts managed by one account manager, paged. */
    public PageResponse<AccountSummaryDto> getManagerAccounts(String managerCode, Pageable pageable) {
        String code = Keys.require(managerCode, "managerCode");
        return PageResponse.of(accounts.findByCodgest(code, pageable), AccountMapper::toAccountSummaryDto);
    }

    /** True when the account number exists in at least one currency / branch. */
    public boolean accountNumberExists(String accountNumber) {
        return accounts.existsByNumcpte(Keys.require(accountNumber, "accountNumber"));
    }

    /**
     * Loads the account entity or fails with 404. Public so that the services of other modules
     * (transfer, cheque, loan, ...) check an account the same way; it returns the entity, not a DTO,
     * and must never be exposed by a controller.
     */
    public Account requireAccount(String accountNumber, String currencyCode, String branchCode) {
        AccountId id = new AccountId(
                Keys.require(accountNumber, "accountNumber"),
                Keys.require(currencyCode, "currencyCode"),
                Keys.require(branchCode, "branchCode"));
        return accounts.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Account", id.getNumcpte() + "/" + id.getCoddev() + "/" + id.getCodage()));
    }
}
