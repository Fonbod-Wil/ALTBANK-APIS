package org.altbankapi.k48.moneyservice.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import org.altbankapi.k48.common.dto.repository.spec.SpecBuilder;
import org.altbankapi.k48.moneyservice.dto.request.FlashTransferFilter;
import org.altbankapi.k48.moneyservice.entity.FlashTransfer;

/**
 * Translates {@link FlashTransferFilter} into a {@link Specification} on {@link FlashTransfer}.
 *
 * <p>Every criterion is optional: a null or blank filter value adds no restriction. Mapping:
 * <ul>
 *   <li>referenceNumber = referenceNumber (REFERENCE_NUMBER)</li>
 *   <li>senderPhone = senderPhone (SENDER_PHONE)</li>
 *   <li>beneficiaryPhone = benefPhone (BENEF_PHONE)</li>
 * </ul>
 */
public final class FlashTransferSpecifications {

    private FlashTransferSpecifications() {
    }

    /** Builds the specification for a filter; a null filter means "no restriction". */
    public static Specification<FlashTransfer> from(FlashTransferFilter filter) {
        if (filter == null) {
            return SpecBuilder.<FlashTransfer>create().build();
        }
        return SpecBuilder.<FlashTransfer>create()
                .eq("referenceNumber", filter.getReferenceNumber())
                .eq("senderPhone", filter.getSenderPhone())
                .eq("benefPhone", filter.getBeneficiaryPhone())
                .build();
    }
}
