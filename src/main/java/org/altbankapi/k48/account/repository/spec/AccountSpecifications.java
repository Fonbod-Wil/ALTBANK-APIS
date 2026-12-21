package org.altbankapi.k48.account.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.account.dto.request.AccountFilter;
import org.altbankapi.k48.account.entity.Account;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;

/**
 * Translates {@link AccountFilter} into a {@link Specification} on {@link Account}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 *   <li>status = etatcpte (ETATCPTE)</li>
 *   <li>customerCode = codmut (CODMUT)</li>
 *   <li>productCode = codprod (CODPROD)</li>
 * </ul>
 */
public final class AccountSpecifications {

    private AccountSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<Account> from(AccountFilter filter) {
        if (filter == null) {
            return SpecBuilder.<Account>create().build();
        }
        return SpecBuilder.<Account>create()
                .eq("codage", filter.getBranchCode())
                .eq("coddev", filter.getCurrencyCode())
                .eq("etatcpte", filter.getStatus())
                .eq("codmut", filter.getCustomerCode())
                .eq("codprod", filter.getProductCode())
                .build();
    }
}
