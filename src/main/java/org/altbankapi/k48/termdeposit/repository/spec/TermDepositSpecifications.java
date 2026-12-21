package org.altbankapi.k48.termdeposit.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.termdeposit.dto.request.TermDepositFilter;
import org.altbankapi.k48.termdeposit.entity.TermDeposit;

/**
 * Translates {@link TermDepositFilter} into a {@link Specification} on {@link TermDeposit}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>customerCode = codclient (CODCLIENT)</li>
 *   <li>status = etatdat (ETATDAT)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 * </ul>
 */
public final class TermDepositSpecifications {

    private TermDepositSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<TermDeposit> from(TermDepositFilter filter) {
        if (filter == null) {
            return SpecBuilder.<TermDeposit>create().build();
        }
        return SpecBuilder.<TermDeposit>create()
                .eq("codage", filter.getBranchCode())
                .eq("codclient", filter.getCustomerCode())
                .eq("etatdat", filter.getStatus())
                .eq("coddev", filter.getCurrencyCode())
                .build();
    }
}
