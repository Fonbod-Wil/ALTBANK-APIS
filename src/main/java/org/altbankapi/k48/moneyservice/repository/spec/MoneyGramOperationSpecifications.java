package org.altbankapi.k48.moneyservice.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.moneyservice.dto.request.MoneyGramFilter;
import org.altbankapi.k48.moneyservice.entity.MoneyGramOperation;

/**
 * Translates {@link MoneyGramFilter} into a {@link Specification} on {@link MoneyGramOperation}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>status = etatope (ETATOPE)</li>
 *   <li>from..to inclusive days on dteComptable (DTE_COMPTABLE)</li>
 * </ul>
 */
public final class MoneyGramOperationSpecifications {

    private MoneyGramOperationSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<MoneyGramOperation> from(MoneyGramFilter filter) {
        if (filter == null) {
            return SpecBuilder.<MoneyGramOperation>create().build();
        }
        return SpecBuilder.<MoneyGramOperation>create()
                .eq("codage", filter.getBranchCode())
                .eq("etatope", filter.getStatus())
                .dateRange("dteComptable", filter.getFrom(), filter.getTo())
                .build();
    }
}
