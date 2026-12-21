package org.altbankapi.k48.moneyservice.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.moneyservice.dto.request.FlashCashDouaneFilter;
import org.altbankapi.k48.moneyservice.entity.FlashCashCustoms;

/**
 * Translates {@link FlashCashDouaneFilter} into a {@link Specification} on {@link FlashCashCustoms}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>status = etatFcd (ETAT_FCD)</li>
 * </ul>
 */
public final class FlashCashCustomsSpecifications {

    private FlashCashCustomsSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<FlashCashCustoms> from(FlashCashDouaneFilter filter) {
        if (filter == null) {
            return SpecBuilder.<FlashCashCustoms>create().build();
        }
        return SpecBuilder.<FlashCashCustoms>create()
                .eq("codage", filter.getBranchCode())
                .eq("etatFcd", filter.getStatus())
                .build();
    }
}
