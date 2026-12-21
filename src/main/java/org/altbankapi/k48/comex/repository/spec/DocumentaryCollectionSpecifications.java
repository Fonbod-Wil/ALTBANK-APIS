package org.altbankapi.k48.comex.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.comex.dto.request.DocumentaryCollectionFilter;
import org.altbankapi.k48.comex.entity.DocumentaryCollection;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;

/**
 * Translates {@link DocumentaryCollectionFilter} into a {@link Specification} on {@link DocumentaryCollection}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>status = etatrdoc (ETATRDOC)</li>
 *   <li>accountNumber = numcpte (NUMCPTE)</li>
 * </ul>
 */
public final class DocumentaryCollectionSpecifications {

    private DocumentaryCollectionSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<DocumentaryCollection> from(DocumentaryCollectionFilter filter) {
        if (filter == null) {
            return SpecBuilder.<DocumentaryCollection>create().build();
        }
        return SpecBuilder.<DocumentaryCollection>create()
                .eq("codage", filter.getBranchCode())
                .eq("etatrdoc", filter.getStatus())
                .eq("numcpte", filter.getAccountNumber())
                .build();
    }
}
