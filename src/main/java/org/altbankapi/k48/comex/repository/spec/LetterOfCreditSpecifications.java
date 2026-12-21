package org.altbankapi.k48.comex.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.comex.dto.request.LetterOfCreditFilter;
import org.altbankapi.k48.comex.entity.LetterOfCredit;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;

/**
 * Translates {@link LetterOfCreditFilter} into a {@link Specification} on {@link LetterOfCredit}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>status = etatcdoc (ETATCDOC)</li>
 *   <li>accountNumber = numcpte (NUMCPTE)</li>
 *   <li>currencyCode = coddevcdoc (CODDEVCDOC)</li>
 * </ul>
 */
public final class LetterOfCreditSpecifications {

    private LetterOfCreditSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<LetterOfCredit> from(LetterOfCreditFilter filter) {
        if (filter == null) {
            return SpecBuilder.<LetterOfCredit>create().build();
        }
        return SpecBuilder.<LetterOfCredit>create()
                .eq("codage", filter.getBranchCode())
                .eq("etatcdoc", filter.getStatus())
                .eq("numcpte", filter.getAccountNumber())
                .eq("coddevcdoc", filter.getCurrencyCode())
                .build();
    }
}
