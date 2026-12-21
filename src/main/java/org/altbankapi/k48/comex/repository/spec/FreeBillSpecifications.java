package org.altbankapi.k48.comex.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.comex.dto.request.BillFilter;
import org.altbankapi.k48.comex.entity.FreeBill;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;

/**
 * Translates {@link BillFilter} into a {@link Specification} on {@link FreeBill}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>status = etateff (ETATEFF)</li>
 *   <li>accountNumber = numcpte (NUMCPTE)</li>
 * </ul>
 */
public final class FreeBillSpecifications {

    private FreeBillSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<FreeBill> from(BillFilter filter) {
        if (filter == null) {
            return SpecBuilder.<FreeBill>create().build();
        }
        return SpecBuilder.<FreeBill>create()
                .eq("codage", filter.getBranchCode())
                .eq("etateff", filter.getStatus())
                .eq("numcpte", filter.getAccountNumber())
                .build();
    }
}
