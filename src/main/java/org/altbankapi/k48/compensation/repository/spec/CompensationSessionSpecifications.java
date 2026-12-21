package org.altbankapi.k48.compensation.repository.spec;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.compensation.dto.request.CompensationSessionFilter;
import org.altbankapi.k48.compensation.entity.CompensationSession;

/**
 * Translates {@link CompensationSessionFilter} into a {@link Specification} on {@link CompensationSession}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 *   <li>clearingType = typecompens (TYPECOMPENS)</li>
 *   <li>status = etatcomp (ETATCOMP)</li>
 *   <li>from..to inclusive days on dtecompense (DTECOMPENSE)</li>
 * </ul>
 */
public final class CompensationSessionSpecifications {

    private CompensationSessionSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<CompensationSession> from(CompensationSessionFilter filter) {
        if (filter == null) {
            return SpecBuilder.<CompensationSession>create().build();
        }
        return SpecBuilder.<CompensationSession>create()
                .eq("codage", filter.getBranchCode())
                .eq("coddev", filter.getCurrencyCode())
                .eq("typecompens", filter.getClearingType())
                .eq("etatcomp", filter.getStatus())
                .dateRange("dtecompense", filter.getFrom(), filter.getTo())
                .build();
    }
}
