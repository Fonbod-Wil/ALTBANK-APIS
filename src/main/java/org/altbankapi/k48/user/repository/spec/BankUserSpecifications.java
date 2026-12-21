package org.altbankapi.k48.user.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.user.dto.request.UserFilter;
import org.altbankapi.k48.user.entity.BankUser;

/**
 * Translates {@link UserFilter} into a {@link Specification} on {@link BankUser}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>name contains (case-insensitive) in nom (NOM)</li>
 *   <li>branchCode = codagedft (CODAGEDFT)</li>
 *   <li>suspended = suspendu (SUSPENDU)</li>
 * </ul>
 */
public final class BankUserSpecifications {

    private BankUserSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<BankUser> from(UserFilter filter) {
        if (filter == null) {
            return SpecBuilder.<BankUser>create().build();
        }
        return SpecBuilder.<BankUser>create()
                .containsIgnoreCase(filter.getName(), "nom")
                .eq("codagedft", filter.getBranchCode())
                .eq("suspendu", filter.getSuspended())
                .build();
    }
}
