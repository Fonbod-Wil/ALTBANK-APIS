package org.altbankapi.k48.loan.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.loan.dto.request.LoanFilter;
import org.altbankapi.k48.loan.entity.Loan;

/**
 * Translates {@link LoanFilter} into a {@link Specification} on {@link Loan}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 *   <li>customerCode = codmut (CODMUT)</li>
 *   <li>status = etatcredit (ETATCREDIT)</li>
 *   <li>loanTypeCode = codtypecred (CODTYPECRED)</li>
 * </ul>
 */
public final class LoanSpecifications {

    private LoanSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<Loan> from(LoanFilter filter) {
        if (filter == null) {
            return SpecBuilder.<Loan>create().build();
        }
        return SpecBuilder.<Loan>create()
                .eq("codage", filter.getBranchCode())
                .eq("coddev", filter.getCurrencyCode())
                .eq("codmut", filter.getCustomerCode())
                .eq("etatcredit", filter.getStatus())
                .eq("codtypecred", filter.getLoanTypeCode())
                .build();
    }
}
