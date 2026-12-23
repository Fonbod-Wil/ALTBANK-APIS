package org.altbankapi.k48.security.session;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/** Development only: one instance, emptied at restart. */
public class InMemorySessionStore implements SessionStore {

    private final Map<String, AuthSession> sessions = new ConcurrentHashMap<>();

    @Override
    public void create(AuthSession session) {
        Instant now = Instant.now();
        sessions.values().removeIf(s -> !s.absoluteExpiresAt().isAfter(now));
        sessions.put(session.id(), session);
    }

    @Override
    public Optional<AuthSession> find(String id) {
        return Optional.ofNullable(sessions.get(id));
    }

    @Override
    public boolean rotate(String id, String expectedHash, String newHash, Instant newIdleExpiry) {
        boolean[] done = {false};
        sessions.computeIfPresent(id, (key, s) -> {
            if (s.revoked() || !s.refreshHash().equals(expectedHash)) {
                return s;
            }
            done[0] = true;
            return new AuthSession(id, s.userCode(), newHash, expectedHash, newIdleExpiry,
                    s.absoluteExpiresAt(), false);
        });
        return done[0];
    }

    @Override
    public void revoke(String id) {
        sessions.computeIfPresent(id, (key, s) -> revoked(s));
    }

    @Override
    public void revokeAllForUser(String userCode) {
        sessions.replaceAll((key, s) -> s.userCode().equals(userCode) ? revoked(s) : s);
    }

    private static AuthSession revoked(AuthSession s) {
        return new AuthSession(s.id(), s.userCode(), s.refreshHash(), s.previousHash(), s.idleExpiresAt(),
                s.absoluteExpiresAt(), true);
    }
}
