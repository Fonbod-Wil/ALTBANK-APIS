package org.altbankapi.k48.cheque.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.cheque.dto.request.ChequeBookFilter;
import org.altbankapi.k48.cheque.entity.ChequeBook;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;

/**
 * Translates {@link ChequeBookFilter} into a {@link Specification} on {@link ChequeBook}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>accountNumber = numcpteper (NUMCPTEPER)</li>
 *   <li>status = situationchr (SITUATIONCHR)</li>
 * </ul>
 */
public final class ChequeBookSpecifications {

    private ChequeBookSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<ChequeBook> from(ChequeBookFilter filter) {
        if (filter == null) {
            return SpecBuilder.<ChequeBook>create().build();
        }
        return SpecBuilder.<ChequeBook>create()
                .eq("codage", filter.getBranchCode())
                .eq("numcpteper", filter.getAccountNumber())
                .eq("situationchr", filter.getStatus())
                .build();
    }
}
