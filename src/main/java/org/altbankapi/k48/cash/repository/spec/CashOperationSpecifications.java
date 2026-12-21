package org.altbankapi.k48.cash.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.cash.dto.request.CashOperationFilter;
import org.altbankapi.k48.cash.entity.CashOperation;
import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;

/**
 * Translates {@link CashOperationFilter} into a {@link Specification} on {@link CashOperation}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>cashDeskCode = codcais (CODCAIS)</li>
 *   <li>operationTypeCode = codtypeope (CODTYPEOPE)</li>
 *   <li>accountNumber = numcpte (NUMCPTE)</li>
 *   <li>status = etatope (ETATOPE)</li>
 *   <li>from..to inclusive days on dteComptable (DTE_COMPTABLE)</li>
 * </ul>
 */
public final class CashOperationSpecifications {

    private CashOperationSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<CashOperation> from(CashOperationFilter filter) {
        if (filter == null) {
            return SpecBuilder.<CashOperation>create().build();
        }
        return SpecBuilder.<CashOperation>create()
                .eq("codage", filter.getBranchCode())
                .eq("codcais", filter.getCashDeskCode())
                .eq("codtypeope", filter.getOperationTypeCode())
                .eq("numcpte", filter.getAccountNumber())
                .eq("etatope", filter.getStatus())
                .dateRange("dteComptable", filter.getFrom(), filter.getTo())
                .build();
    }
}
