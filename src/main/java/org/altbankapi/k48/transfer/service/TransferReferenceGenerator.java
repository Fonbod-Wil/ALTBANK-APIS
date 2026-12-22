package org.altbankapi.k48.transfer.service;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.transfer.repository.TransferSequenceRepository;
import org.springframework.stereotype.Component;

/**
 * Produces the next VIREMENT.REFVIR from SEQ_VIREMENT.
 *
 * <p>OPEN: how existing rows format the number (padding, branch prefix) is not confirmed yet, so
 * {@link #format} keeps the raw number. It is the only place to change once the rule is known.
 * Each call consumes a sequence value, even if the caller later rolls back.
 */
@Component
@RequiredArgsConstructor
public class TransferReferenceGenerator {

    private final TransferSequenceRepository sequence;

    /** Next reference for a transfer of the given branch. */
    public String next(String branchCode) {
        return format(sequence.nextValue(), branchCode);
    }

    String format(long sequenceValue, String branchCode) {
        return Long.toString(sequenceValue);
    }
}
