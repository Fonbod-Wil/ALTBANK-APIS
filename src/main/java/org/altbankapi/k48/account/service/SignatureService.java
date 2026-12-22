package org.altbankapi.k48.account.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.account.dto.response.SignatureDto;
import org.altbankapi.k48.account.entity.Account;
import org.altbankapi.k48.account.mapper.AccountMapper;
import org.altbankapi.k48.account.repository.MandataryRepository;
import org.altbankapi.k48.common.service.Keys;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Account mandataries and authorised signatories (MANDATAIRES). The signature image is never returned. */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SignatureService {

    private final AccountService accountService;
    private final MandataryRepository mandataries;

    /** Mandataries of one account. */
    public List<SignatureDto> getAccountSignatories(String accountNumber, String currencyCode, String branchCode) {
        Account account = accountService.requireAccount(accountNumber, currencyCode, branchCode);
        return mandataries.findByNumcpteAndCoddevAndCodage(account.getNumcpte(), account.getCoddev(), account.getCodage())
                .stream().map(AccountMapper::toSignatureDto).toList();
    }

    /** Mandataries declared by one customer (MANDATAIRES.CODCLIENT). */
    public List<SignatureDto> getCustomerSignatories(String customerCode) {
        String code = Keys.require(customerCode, "customerCode");
        return mandataries.findByCodclient(code).stream().map(AccountMapper::toSignatureDto).toList();
    }

    /** Mandataries that are themselves customers of the bank (MANDATAIRES.CODMUT). */
    public List<SignatureDto> getMandatariesByMemberCode(String memberCode) {
        String code = Keys.require(memberCode, "memberCode");
        return mandataries.findByCodmut(code).stream().map(AccountMapper::toSignatureDto).toList();
    }
}
