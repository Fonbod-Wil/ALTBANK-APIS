package org.altbankapi.k48.guarantee.repository.spec;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.guarantee.dto.request.CautionFilter;
import org.altbankapi.k48.guarantee.entity.Caution;

/**
 * Translates {@link CautionFilter} into a {@link Specification} on {@link Caution}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>customerCode = codclt (CODCLT)</li>
 *   <li>status = etat (ETAT)</li>
 *   <li>typeReference = reftypecaution (REFTYPECAUTION)</li>
 * </ul>
 */
public final class CautionSpecifications {

    private CautionSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<Caution> from(CautionFilter filter) {
        if (filter == null) {
            return SpecBuilder.<Caution>create().build();
        }
        return SpecBuilder.<Caution>create()
                .eq("codage", filter.getBranchCode())
                .eq("codclt", filter.getCustomerCode())
                .eq("etat", filter.getStatus())
                .eq("reftypecaution", filter.getTypeReference())
                .build();
    }
}
