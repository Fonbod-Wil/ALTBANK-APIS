package org.altbankapi.k48.security.session;

import java.time.Instant;
import java.util.Optional;

public interface SessionStore {

    void create(AuthSession session);

    Optional<AuthSession> find(String id);

    default boolean isActive(String id, Instant now) {
        return find(id).map(s -> s.isActive(now)).orElse(false);
    }

    /** Compare-and-set: false if {@code expectedHash} is no longer current. */
    boolean rotate(String id, String expectedHash, String newHash, Instant newIdleExpiry);

    void revoke(String id);

    void revokeAllForUser(String userCode);
}
