package org.altbankapi.k48.comex.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.comex.dto.request.BillFilter;
import org.altbankapi.k48.comex.entity.Bill;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;

/**
 * Translates {@link BillFilter} into a {@link Specification} on {@link Bill}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>status = etateffet (ETATEFFET)</li>
 *   <li>accountNumber = numcpteTire (NUMCPTE_TIRE)</li>
 * </ul>
 */
public final class BillSpecifications {

    private BillSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<Bill> from(BillFilter filter) {
        if (filter == null) {
            return SpecBuilder.<Bill>create().build();
        }
        return SpecBuilder.<Bill>create()
                .eq("codage", filter.getBranchCode())
                .eq("etateffet", filter.getStatus())
                .eq("numcpteTire", filter.getAccountNumber())
                .build();
    }
}
