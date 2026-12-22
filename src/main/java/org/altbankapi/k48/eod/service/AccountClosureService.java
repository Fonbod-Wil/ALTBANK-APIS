package org.altbankapi.k48.eod.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.eod.dto.request.AccountClosureFilter;
import org.altbankapi.k48.eod.dto.response.AccountClosureDto;
import org.altbankapi.k48.eod.entity.AccountClosingCondition;
import org.altbankapi.k48.eod.entity.ClosingCondition;
import org.altbankapi.k48.eod.mapper.EodMapper;
import org.altbankapi.k48.eod.repository.AccountClosingConditionRepository;
import org.altbankapi.k48.eod.repository.ClosingConditionRepository;
import org.altbankapi.k48.eod.repository.spec.AccountClosingConditionSpecifications;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Account closing (interest-calculation) conditions: the condition catalogue (COND_ARRETE) and the
 * condition attached to each account (COND_ARRETE_COMPTE).
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AccountClosureService {

    private final ClosingConditionRepository conditions;
    private final AccountClosingConditionRepository accountConditions;

    /** The condition catalogue ordered by reference (small parameter table; account fields are null). */
    public List<AccountClosureDto> getClosingConditions() {
        return conditions.findAllByOrderByRefcondarreteAsc().stream()
                .map(c -> EodMapper.toAccountClosureDto(c, null)).toList();
    }

    /** Closing conditions attached to one account, with the rates and fees of each condition. */
    public List<AccountClosureDto> getAccountClosure(String accountNumber, String currencyCode, String branchCode) {
        List<AccountClosingCondition> links = accountConditions.findByNumcpteAndCoddevAndCodage(
                Keys.require(accountNumber, "accountNumber"),
                Keys.require(currencyCode, "currencyCode"),
                Keys.require(branchCode, "branchCode"));
        return toDtos(links);
    }

    /** Filtered, paged account-to-condition links (branch, account, currency; all optional). */
    public PageResponse<AccountClosureDto> searchAccountClosures(AccountClosureFilter filter, Pageable pageable) {
        var page = accountConditions.findAll(AccountClosingConditionSpecifications.from(filter), pageable);
        Map<String, ClosingCondition> byRef = catalogue();
        return PageResponse.of(page, link -> toDto(byRef, link));
    }

    private List<AccountClosureDto> toDtos(List<AccountClosingCondition> links) {
        Map<String, ClosingCondition> byRef = catalogue();
        return links.stream().map(link -> toDto(byRef, link)).toList();
    }

    private static AccountClosureDto toDto(Map<String, ClosingCondition> byRef, AccountClosingCondition link) {
        ClosingCondition condition = byRef.get(link.getRefcondarrete());
        return condition == null ? EodMapper.toAccountClosureDto(link) : EodMapper.toAccountClosureDto(condition, link);
    }

    private Map<String, ClosingCondition> catalogue() {
        return conditions.findAllByOrderByRefcondarreteAsc().stream()
                .collect(Collectors.toMap(ClosingCondition::getRefcondarrete, Function.identity(), (a, b) -> a));
    }
}
