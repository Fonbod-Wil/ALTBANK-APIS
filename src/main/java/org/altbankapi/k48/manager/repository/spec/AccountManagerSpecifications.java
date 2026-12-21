package org.altbankapi.k48.manager.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.manager.dto.request.ManagerFilter;
import org.altbankapi.k48.manager.entity.AccountManager;

/**
 * Translates {@link ManagerFilter} into a {@link Specification} on {@link AccountManager}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>name contains (case-insensitive) in nom (NOM)</li>
 * </ul>
 */
public final class AccountManagerSpecifications {

    private AccountManagerSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<AccountManager> from(ManagerFilter filter) {
        if (filter == null) {
            return SpecBuilder.<AccountManager>create().build();
        }
        return SpecBuilder.<AccountManager>create()
                .eq("codage", filter.getBranchCode())
                .containsIgnoreCase(filter.getName(), "nom")
                .build();
    }
}
