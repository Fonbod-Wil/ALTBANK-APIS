package org.altbankapi.k48.comex.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.comex.dto.request.SwiftMessageFilter;
import org.altbankapi.k48.comex.entity.SwiftTransfer;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;

/**
 * Translates {@link SwiftMessageFilter} into a {@link Specification} on {@link SwiftTransfer}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>beneficiaryIban = benefIban (BENEF_IBAN)</li>
 * </ul>
 */
public final class SwiftTransferSpecifications {

    private SwiftTransferSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<SwiftTransfer> from(SwiftMessageFilter filter) {
        if (filter == null) {
            return SpecBuilder.<SwiftTransfer>create().build();
        }
        return SpecBuilder.<SwiftTransfer>create()
                .eq("benefIban", filter.getBeneficiaryIban())
                .build();
    }
}
