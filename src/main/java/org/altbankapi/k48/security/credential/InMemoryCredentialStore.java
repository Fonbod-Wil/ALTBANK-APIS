package org.altbankapi.k48.security.credential;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/** Development only. */
public class InMemoryCredentialStore implements CredentialStore {

    private record Attempts(int count, Instant lockedUntil) {
    }

    private final Map<String, Credential> credentials = new ConcurrentHashMap<>();
    private final Map<String, Attempts> attempts = new ConcurrentHashMap<>();

    @Override
    public Optional<Credential> find(String userCode) {
        return Optional.ofNullable(credentials.get(userCode));
    }

    @Override
    public boolean tryAttempt(String userCode, int maxAttempts, Duration lock, Instant now) {
        boolean[] allowed = {true};
        attempts.compute(userCode, (key, old) -> {
            if (old != null && old.lockedUntil() != null && old.lockedUntil().isAfter(now)) {
                allowed[0] = false;
                return old;
            }
            int count = old == null || old.lockedUntil() != null ? 1 : old.count() + 1;
            return new Attempts(count, count >= maxAttempts ? now.plus(lock) : null);
        });
        return allowed[0];
    }

    @Override
    public void resetAttempts(String userCode) {
        attempts.remove(userCode);
    }

    @Override
    public void save(Credential credential) {
        credentials.put(credential.userCode(), credential);
        resetAttempts(credential.userCode());
    }

    @Override
    public void insertIfAbsent(String userCode, String passwordHash) {
        credentials.putIfAbsent(userCode, new Credential(userCode, passwordHash, true));
    }
}
