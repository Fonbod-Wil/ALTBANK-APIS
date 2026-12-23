package org.altbankapi.k48.security.credential;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

public interface CredentialStore {

    Optional<Credential> find(String userCode);

    /**
     * Counts an attempt BEFORE the password is checked, atomically, so parallel guesses cannot slip
     * past the limit. Returns false while the account is locked.
     */
    boolean tryAttempt(String userCode, int maxAttempts, Duration lock, Instant now);

    /** Clears the attempt counter and any lock. */
    void resetAttempts(String userCode);

    /** Creates or replaces the password, and clears the lock. */
    void save(Credential credential);

    /** First password of a user; does nothing if one exists. */
    void insertIfAbsent(String userCode, String passwordHash);
}
