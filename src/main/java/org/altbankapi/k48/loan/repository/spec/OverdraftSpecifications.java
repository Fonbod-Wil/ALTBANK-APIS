package org.altbankapi.k48.loan.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.loan.dto.request.OverdraftFilter;
import org.altbankapi.k48.loan.entity.Overdraft;

/**
 * Translates {@link OverdraftFilter} into a {@link Specification} on {@link Overdraft}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>accountNumber = numcpte (NUMCPTE)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 *   <li>status = etatdec (ETATDEC)</li>
 * </ul>
 */
public final class OverdraftSpecifications {

    private OverdraftSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<Overdraft> from(OverdraftFilter filter) {
        if (filter == null) {
            return SpecBuilder.<Overdraft>create().build();
        }
        return SpecBuilder.<Overdraft>create()
                .eq("codage", filter.getBranchCode())
                .eq("numcpte", filter.getAccountNumber())
                .eq("coddev", filter.getCurrencyCode())
                .eq("etatdec", filter.getStatus())
                .build();
    }
}
