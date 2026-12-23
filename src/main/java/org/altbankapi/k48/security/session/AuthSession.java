package org.altbankapi.k48.security.session;

import java.time.Instant;

/** One login. Only SHA-256 digests of refresh tokens are kept. */
public record AuthSession(String id, String userCode, String refreshHash, String previousHash,
        Instant idleExpiresAt, Instant absoluteExpiresAt, boolean revoked) {

    public boolean isActive(Instant now) {
        return !revoked && now.isBefore(idleExpiresAt) && now.isBefore(absoluteExpiresAt);
    }
}
