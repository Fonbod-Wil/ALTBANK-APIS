package org.altbankapi.k48.eod.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.eod.dto.request.InterestJournalFilter;
import org.altbankapi.k48.eod.entity.InterestJournal;

/**
 * Translates {@link InterestJournalFilter} into a {@link Specification} on {@link InterestJournal}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>accountNumber = numcpte (NUMCPTE)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 *   <li>from..to inclusive days on dtecomptable (DTECOMPTABLE)</li>
 * </ul>
 */
public final class InterestJournalSpecifications {

    private InterestJournalSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<InterestJournal> from(InterestJournalFilter filter) {
        if (filter == null) {
            return SpecBuilder.<InterestJournal>create().build();
        }
        return SpecBuilder.<InterestJournal>create()
                .eq("codage", filter.getBranchCode())
                .eq("numcpte", filter.getAccountNumber())
                .eq("coddev", filter.getCurrencyCode())
                .dateRange("dtecomptable", filter.getFrom(), filter.getTo())
                .build();
    }
}
