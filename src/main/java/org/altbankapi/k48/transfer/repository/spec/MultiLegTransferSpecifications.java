package org.altbankapi.k48.transfer.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.transfer.dto.request.MultiLegTransferFilter;
import org.altbankapi.k48.transfer.entity.MultiLegTransfer;

/**
 * Translates {@link MultiLegTransferFilter} into a {@link Specification} on {@link MultiLegTransfer}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>transactionId = transId (TRANS_ID)</li>
 *   <li>multipleTransferId = virMultId (VIR_MULT_ID)</li>
 * </ul>
 */
public final class MultiLegTransferSpecifications {

    private MultiLegTransferSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<MultiLegTransfer> from(MultiLegTransferFilter filter) {
        if (filter == null) {
            return SpecBuilder.<MultiLegTransfer>create().build();
        }
        return SpecBuilder.<MultiLegTransfer>create()
                .eq("transId", filter.getTransactionId())
                .eq("virMultId", filter.getMultipleTransferId())
                .build();
    }
}
