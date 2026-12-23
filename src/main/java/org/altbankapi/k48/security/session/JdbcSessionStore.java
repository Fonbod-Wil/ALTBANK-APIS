package org.altbankapi.k48.security.session;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Optional;

/** Table API_SESSION, see db/security-schema-oracle.sql. */
@RequiredArgsConstructor
public class JdbcSessionStore implements SessionStore {

    private final JdbcClient jdbc;

    @Override
    public void create(AuthSession s) {
        jdbc.sql("""
                        INSERT INTO API_SESSION (SESSION_ID, CODUTI, REFRESH_HASH, IDLE_EXPIRES_AT,
                                                 ABSOLUTE_EXPIRES_AT, REVOKED)
                        VALUES (:id, :code, :hash, :idle, :absolute, 'N')""")
                .param("id", s.id())
                .param("code", s.userCode())
                .param("hash", s.refreshHash())
                .param("idle", Timestamp.from(s.idleExpiresAt()))
                .param("absolute", Timestamp.from(s.absoluteExpiresAt()))
                .update();
    }

    @Override
    public Optional<AuthSession> find(String id) {
        return jdbc.sql("""
                        SELECT CODUTI, REFRESH_HASH, PREVIOUS_HASH, IDLE_EXPIRES_AT, ABSOLUTE_EXPIRES_AT, REVOKED
                          FROM API_SESSION WHERE SESSION_ID = :id""")
                .param("id", id)
                .query((rs, n) -> new AuthSession(id, rs.getString(1), rs.getString(2), rs.getString(3),
                        rs.getTimestamp(4).toInstant(), rs.getTimestamp(5).toInstant(),
                        !"N".equals(rs.getString(6))))
                .optional();
    }

    @Override
    public boolean rotate(String id, String expectedHash, String newHash, Instant newIdleExpiry) {
        return jdbc.sql("""
                        UPDATE API_SESSION SET REFRESH_HASH = :newHash, PREVIOUS_HASH = :oldHash,
                               IDLE_EXPIRES_AT = :idle
                         WHERE SESSION_ID = :id AND REFRESH_HASH = :oldHash AND REVOKED = 'N'""")
                .param("newHash", newHash)
                .param("oldHash", expectedHash)
                .param("idle", Timestamp.from(newIdleExpiry))
                .param("id", id)
                .update() == 1;
    }

    @Override
    public void revoke(String id) {
        jdbc.sql("UPDATE API_SESSION SET REVOKED = 'Y' WHERE SESSION_ID = :id").param("id", id).update();
    }

    @Override
    public void revokeAllForUser(String userCode) {
        jdbc.sql("UPDATE API_SESSION SET REVOKED = 'Y' WHERE CODUTI = :code").param("code", userCode).update();
    }
}
