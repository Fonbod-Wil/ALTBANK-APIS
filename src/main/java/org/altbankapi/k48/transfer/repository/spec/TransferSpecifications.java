package org.altbankapi.k48.transfer.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.transfer.dto.request.TransferFilter;
import org.altbankapi.k48.transfer.entity.Transfer;

/**
 * Translates {@link TransferFilter} into a {@link Specification} on {@link Transfer}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 *   <li>status = etatvir (ETATVIR)</li>
 *   <li>operationTypeCode = codtypeope (CODTYPEOPE)</li>
 *   <li>customerCode = any of codclientod (CODCLIENTOD), codclientben (CODCLIENTBEN)</li>
 *   <li>debitAccount = cpteadebiter (CPTEADEBITER)</li>
 *   <li>from..to inclusive days on dtecomp (DTECOMP)</li>
 * </ul>
 */
public final class TransferSpecifications {

    private TransferSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<Transfer> from(TransferFilter filter) {
        if (filter == null) {
            return SpecBuilder.<Transfer>create().build();
        }
        return SpecBuilder.<Transfer>create()
                .eq("codage", filter.getBranchCode())
                .eq("coddev", filter.getCurrencyCode())
                .eq("etatvir", filter.getStatus())
                .eq("codtypeope", filter.getOperationTypeCode())
                .eqAny(filter.getCustomerCode(), "codclientod", "codclientben")
                .eq("cpteadebiter", filter.getDebitAccount())
                .dateRange("dtecomp", filter.getFrom(), filter.getTo())
                .build();
    }
}
