package org.altbankapi.k48.moneyservice.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.moneyservice.dto.request.FlashCashFilter;
import org.altbankapi.k48.moneyservice.entity.FlashCash;

/**
 * Translates {@link FlashCashFilter} into a {@link Specification} on {@link FlashCash}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>status = etatactfc (ETATACTFC)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 * </ul>
 */
public final class FlashCashSpecifications {

    private FlashCashSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<FlashCash> from(FlashCashFilter filter) {
        if (filter == null) {
            return SpecBuilder.<FlashCash>create().build();
        }
        return SpecBuilder.<FlashCash>create()
                .eq("codage", filter.getBranchCode())
                .eq("etatactfc", filter.getStatus())
                .eq("coddev", filter.getCurrencyCode())
                .build();
    }
}
