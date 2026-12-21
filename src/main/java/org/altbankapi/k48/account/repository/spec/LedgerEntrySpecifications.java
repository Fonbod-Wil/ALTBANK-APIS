package org.altbankapi.k48.account.repository.spec;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.account.dto.request.MovementFilter;
import org.altbankapi.k48.account.entity.LedgerEntry;


/**
 * Translates {@link MovementFilter} into a {@link Specification} on {@link LedgerEntry}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>from..to inclusive days on dteecriture (DTEECRITURE)</li>
 * </ul>
 */
public final class LedgerEntrySpecifications {

    private LedgerEntrySpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<LedgerEntry> from(MovementFilter filter) {
        if (filter == null) {
            return SpecBuilder.<LedgerEntry>create().build();
        }
        return SpecBuilder.<LedgerEntry>create()
                .dateRange("dteecriture", filter.getFrom(), filter.getTo())
                .build();
    }

    /**
     * Movements of ONE account over a period ({@link MovementFilter}: from/to, inclusive days).
     * The three key parts are mandatory: a missing key must never widen the query to every account.
     */
    public static Specification<LedgerEntry> forAccount(String numcpte, String coddev, String codage,
                                                        MovementFilter filter) {
        SpecBuilder<LedgerEntry> builder = SpecBuilder.<LedgerEntry>create()
                .eqRequired("numcpte", numcpte)
                .eqRequired("coddev", coddev)
                .eqRequired("codage", codage);
        if (filter != null) {
            builder.dateRange("dteecriture", filter.getFrom(), filter.getTo());
        }
        return builder.build();
    }
}
