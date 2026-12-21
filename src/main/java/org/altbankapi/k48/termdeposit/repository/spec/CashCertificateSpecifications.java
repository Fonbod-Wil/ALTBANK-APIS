package org.altbankapi.k48.termdeposit.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.termdeposit.dto.request.CashCertificateFilter;
import org.altbankapi.k48.termdeposit.entity.CashCertificate;

/**
 * Translates {@link CashCertificateFilter} into a {@link Specification} on {@link CashCertificate}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>branchCode = codage (CODAGE)</li>
 *   <li>customerCode = codclient (CODCLIENT)</li>
 *   <li>status = etatbc (ETATBC)</li>
 *   <li>currencyCode = coddev (CODDEV)</li>
 * </ul>
 */
public final class CashCertificateSpecifications {

    private CashCertificateSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<CashCertificate> from(CashCertificateFilter filter) {
        if (filter == null) {
            return SpecBuilder.<CashCertificate>create().build();
        }
        return SpecBuilder.<CashCertificate>create()
                .eq("codage", filter.getBranchCode())
                .eq("codclient", filter.getCustomerCode())
                .eq("etatbc", filter.getStatus())
                .eq("coddev", filter.getCurrencyCode())
                .build();
    }
}
