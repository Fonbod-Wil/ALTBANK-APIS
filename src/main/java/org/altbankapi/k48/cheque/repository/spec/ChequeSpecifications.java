package org.altbankapi.k48.cheque.repository.spec;

import org.altbankapi.k48.cheque.dto.request.ChequeFilter;
import org.altbankapi.k48.cheque.entity.Cheque;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.springframework.data.jpa.domain.Specification;

/**
 * Translates {@link ChequeFilter} into a {@link Specification} on {@link Cheque}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>accountNumber = numcptechq (NUMCPTECHQ)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 *   <li>status = situationchq (SITUATIONCHQ)</li>
 *   <li>bankCode = codbnk (CODBNK)</li>
 * </ul>
 */
public final class ChequeSpecifications {

    private ChequeSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<Cheque> from(ChequeFilter filter) {
        if (filter == null) {
            return SpecBuilder.<Cheque>create().build();
        }
        return SpecBuilder.<Cheque>create()
                .eq("codage", filter.getBranchCode())
                .eq("numcptechq", filter.getAccountNumber())
                .eq("coddev", filter.getCurrencyCode())
                .eq("situationchq", filter.getStatus())
                .eq("codbnk", filter.getBankCode())
                .build();
    }
}
