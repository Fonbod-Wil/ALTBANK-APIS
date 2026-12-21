package org.altbankapi.k48.eod.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.eod.dto.request.AccountClosureFilter;
import org.altbankapi.k48.eod.entity.AccountClosingCondition;

/**
 * Translates {@link AccountClosureFilter} into a {@link Specification} on {@link AccountClosingCondition}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>accountNumber = numcpte (NUMCPTE)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 * </ul>
 */
public final class AccountClosingConditionSpecifications {

    private AccountClosingConditionSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<AccountClosingCondition> from(AccountClosureFilter filter) {
        if (filter == null) {
            return SpecBuilder.<AccountClosingCondition>create().build();
        }
        return SpecBuilder.<AccountClosingCondition>create()
                .eq("codage", filter.getBranchCode())
                .eq("numcpte", filter.getAccountNumber())
                .eq("coddev", filter.getCurrencyCode())
                .build();
    }
}
