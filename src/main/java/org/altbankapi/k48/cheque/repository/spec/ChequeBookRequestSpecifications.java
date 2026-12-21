package org.altbankapi.k48.cheque.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.cheque.dto.request.ChequeBookRequestFilter;
import org.altbankapi.k48.cheque.entity.ChequeBookRequest;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;

/**
 * Translates {@link ChequeBookRequestFilter} into a {@link Specification} on {@link ChequeBookRequest}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>accountNumber = numcpte (NUMCPTE)</li>
 *   <li>status = etatdem (ETATDEM)</li>
 * </ul>
 */
public final class ChequeBookRequestSpecifications {

    private ChequeBookRequestSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<ChequeBookRequest> from(ChequeBookRequestFilter filter) {
        if (filter == null) {
            return SpecBuilder.<ChequeBookRequest>create().build();
        }
        return SpecBuilder.<ChequeBookRequest>create()
                .eq("codage", filter.getBranchCode())
                .eq("numcpte", filter.getAccountNumber())
                .eq("etatdem", filter.getStatus())
                .build();
    }
}
