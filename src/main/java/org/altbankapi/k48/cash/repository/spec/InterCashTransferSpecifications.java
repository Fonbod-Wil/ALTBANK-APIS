package org.altbankapi.k48.cash.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.cash.dto.request.InterCashTransferFilter;
import org.altbankapi.k48.cash.entity.InterCashTransfer;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;

/**
 * Translates {@link InterCashTransferFilter} into a {@link Specification} on {@link InterCashTransfer}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>status = etattrans (ETATTRANS)</li>
 *   <li>from..to inclusive days on dtecompi (DTECOMPI)</li>
 * </ul>
 */
public final class InterCashTransferSpecifications {

    private InterCashTransferSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<InterCashTransfer> from(InterCashTransferFilter filter) {
        if (filter == null) {
            return SpecBuilder.<InterCashTransfer>create().build();
        }
        return SpecBuilder.<InterCashTransfer>create()
                .eq("codage", filter.getBranchCode())
                .eq("etattrans", filter.getStatus())
                .dateRange("dtecompi", filter.getFrom(), filter.getTo())
                .build();
    }
}
