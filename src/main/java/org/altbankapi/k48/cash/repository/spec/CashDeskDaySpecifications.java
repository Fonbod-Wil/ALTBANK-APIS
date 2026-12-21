package org.altbankapi.k48.cash.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.cash.dto.request.CashierSessionFilter;
import org.altbankapi.k48.cash.entity.CashDeskDay;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;

/**
 * Translates {@link CashierSessionFilter} into a {@link Specification} on {@link CashDeskDay}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>cashDeskCode = codcais (CODCAIS)</li>
 *   <li>from..to inclusive days on dteComptable (DTE_COMPTABLE)</li>
 * </ul>
 */
public final class CashDeskDaySpecifications {

    private CashDeskDaySpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<CashDeskDay> from(CashierSessionFilter filter) {
        if (filter == null) {
            return SpecBuilder.<CashDeskDay>create().build();
        }
        return SpecBuilder.<CashDeskDay>create()
                .eq("codage", filter.getBranchCode())
                .eq("codcais", filter.getCashDeskCode())
                .dateRange("dteComptable", filter.getFrom(), filter.getTo())
                .build();
    }
}
