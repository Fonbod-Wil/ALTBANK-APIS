package org.altbankapi.k48.customer.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.account.entity.Account;
import org.altbankapi.k48.account.repository.AccountOppositionRepository;
import org.altbankapi.k48.account.service.AccountService;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.customer.dto.response.OppositionDto;
import org.altbankapi.k48.customer.mapper.CustomerMapper;
import org.altbankapi.k48.customer.repository.CustomerOppositionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/** Oppositions (blocks) on customers (OPPO_MUT) and on accounts (OPPO_CPTE). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OppositionService {

    private final CustomerOppositionRepository customerOppositions;
    private final AccountOppositionRepository accountOppositions;
    private final AccountService accountService;

    /** Oppositions placed on a customer, newest first (scope CUSTOMER). */
    public List<OppositionDto> getCustomerOppositions(String customerCode) {
        String code = Keys.require(customerCode, "customerCode");
        return customerOppositions.findByCodmutOrderByDteoppomutDesc(code).stream()
                .map(CustomerMapper::toOppositionDto).toList();
    }

    /**
     * Every opposition that bears on one account: account-level rows (scope ACCOUNT, newest first)
     * followed by customer-level rows that target this account (scope CUSTOMER).
     */
    public List<OppositionDto> getAccountOppositions(String accountNumber, String currencyCode, String branchCode) {
        Account account = accountService.requireAccount(accountNumber, currencyCode, branchCode);
        List<OppositionDto> result = new ArrayList<>(accountOppositions
                .findByNumcpteAndCoddevAndCodageOrderByDteoppocpteDesc(account.getNumcpte(), account.getCoddev(), account.getCodage())
                .stream().map(CustomerMapper::toOppositionDto).toList());
        result.addAll(customerOppositions
                .findByNumcpteAndCoddevcpteAndCodagecpte(account.getNumcpte(), account.getCoddev(), account.getCodage())
                .stream().map(CustomerMapper::toOppositionDto).toList());
        return result;
    }
}
