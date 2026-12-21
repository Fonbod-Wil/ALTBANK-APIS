package org.altbankapi.k48.transfer.repository;


import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/**
 * Access to the Oracle sequence that numbers transfers (ALTBANK.SEQ_VIREMENT, source of VIREMENT.REFVIR).
 *
 * <p>Calling {@link #nextValue()} <b>consumes</b> a sequence value even if the caller later rolls back, so it must be
 * called exactly once per transfer that is really going to be created. How the raw number is formatted into the
 * string stored in VIREMENT.REFVIR (padding, branch prefix) is NOT known yet and belongs to the service layer once
 * confirmed against existing rows.
 */
@Repository
@RequiredArgsConstructor
public class TransferSequenceRepository {

    private final JdbcClient jdbc;

    /** Next value of ALTBANK.SEQ_VIREMENT. */
    public long nextValue() {
        return jdbc.sql("SELECT SEQ_VIREMENT.NEXTVAL FROM DUAL").query(Long.class).single();
    }
}
