package org.altbankapi.k48.guarantee.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.guarantee.dto.request.GuaranteeFilter;
import org.altbankapi.k48.guarantee.entity.Guarantee;

/**
 * Translates {@link GuaranteeFilter} into a {@link Specification} on {@link Guarantee}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>customerCode = codclient (CODCLIENT)</li>
 *   <li>natureCode = codnatgar (CODNATGAR)</li>
 *   <li>status = situation (SITUATION)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 * </ul>
 */
public final class GuaranteeSpecifications {

    private GuaranteeSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<Guarantee> from(GuaranteeFilter filter) {
        if (filter == null) {
            return SpecBuilder.<Guarantee>create().build();
        }
        return SpecBuilder.<Guarantee>create()
                .eq("codage", filter.getBranchCode())
                .eq("codclient", filter.getCustomerCode())
                .eq("codnatgar", filter.getNatureCode())
                .eq("situation", filter.getStatus())
                .eq("coddev", filter.getCurrencyCode())
                .build();
    }
}
