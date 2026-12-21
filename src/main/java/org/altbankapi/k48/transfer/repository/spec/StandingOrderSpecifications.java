package org.altbankapi.k48.transfer.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.transfer.dto.request.StandingOrderFilter;
import org.altbankapi.k48.transfer.entity.StandingOrder;

/**
 * Translates {@link StandingOrderFilter} into a {@link Specification} on {@link StandingOrder}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>status = etatVirement (ETAT_VIREMENT)</li>
 * </ul>
 */
public final class StandingOrderSpecifications {

    private StandingOrderSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<StandingOrder> from(StandingOrderFilter filter) {
        if (filter == null) {
            return SpecBuilder.<StandingOrder>create().build();
        }
        return SpecBuilder.<StandingOrder>create()
                .eq("codage", filter.getBranchCode())
                .eq("etatVirement", filter.getStatus())
                .build();
    }
}
