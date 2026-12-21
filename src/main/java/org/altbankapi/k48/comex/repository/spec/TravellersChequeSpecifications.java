package org.altbankapi.k48.comex.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.comex.dto.request.TravellersChequeFilter;
import org.altbankapi.k48.comex.entity.TravellersCheque;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;

/**
 * Translates {@link TravellersChequeFilter} into a {@link Specification} on {@link TravellersCheque}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>status = etattc (ETATTC)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 * </ul>
 */
public final class TravellersChequeSpecifications {

    private TravellersChequeSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<TravellersCheque> from(TravellersChequeFilter filter) {
        if (filter == null) {
            return SpecBuilder.<TravellersCheque>create().build();
        }
        return SpecBuilder.<TravellersCheque>create()
                .eq("codage", filter.getBranchCode())
                .eq("etattc", filter.getStatus())
                .eq("coddev", filter.getCurrencyCode())
                .build();
    }
}
