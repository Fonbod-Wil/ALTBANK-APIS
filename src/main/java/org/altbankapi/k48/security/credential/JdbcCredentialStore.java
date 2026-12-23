package org.altbankapi.k48.security.credential;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.simple.JdbcClient;

import java.sql.Timestamp;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

/** Table API_CREDENTIAL, see db/security-schema-oracle.sql. */
@RequiredArgsConstructor
public class JdbcCredentialStore implements CredentialStore {

    private final JdbcClient jdbc;

    @Override
    public Optional<Credential> find(String userCode) {
        return jdbc.sql("SELECT PASSWORD_HASH, MUST_CHANGE FROM API_CREDENTIAL WHERE CODUTI = :code")
                .param("code", userCode)
                .query((rs, n) -> new Credential(userCode, rs.getString(1), "Y".equals(rs.getString(2))))
                .optional();
    }

    @Override
    public boolean tryAttempt(String userCode, int maxAttempts, Duration lock, Instant now) {
        // All right-hand sides see the row as it was before the update.
        return jdbc.sql("""
                        UPDATE API_CREDENTIAL
                           SET FAILED_COUNT = CASE WHEN LOCKED_UNTIL IS NULL THEN FAILED_COUNT + 1 ELSE 1 END,
                               LOCKED_UNTIL = CASE WHEN LOCKED_UNTIL IS NULL AND FAILED_COUNT + 1 >= :max
                                                   THEN :until ELSE NULL END
                         WHERE CODUTI = :code AND (LOCKED_UNTIL IS NULL OR LOCKED_UNTIL <= :now)""")
                .param("max", maxAttempts)
                .param("until", Timestamp.from(now.plus(lock)))
                .param("code", userCode)
                .param("now", Timestamp.from(now))
                .update() == 1;
    }

    @Override
    public void resetAttempts(String userCode) {
        jdbc.sql("UPDATE API_CREDENTIAL SET FAILED_COUNT = 0, LOCKED_UNTIL = NULL WHERE CODUTI = :code")
                .param("code", userCode).update();
    }

    @Override
    public void save(Credential credential) {
        int updated = jdbc.sql("""
                        UPDATE API_CREDENTIAL SET PASSWORD_HASH = :hash, MUST_CHANGE = :must,
                               FAILED_COUNT = 0, LOCKED_UNTIL = NULL, CHANGED_AT = CURRENT_TIMESTAMP
                         WHERE CODUTI = :code""")
                .param("hash", credential.passwordHash())
                .param("must", credential.mustChange() ? "Y" : "N")
                .param("code", credential.userCode())
                .update();
        if (updated == 0) {
            insert(credential);
        }
    }

    @Override
    public void insertIfAbsent(String userCode, String passwordHash) {
        if (find(userCode).isEmpty()) {
            try {
                insert(new Credential(userCode, passwordHash, true));
            } catch (DuplicateKeyException ignored) {
                // Another instance inserted it first.
            }
        }
    }

    private void insert(Credential c) {
        jdbc.sql("""
                        INSERT INTO API_CREDENTIAL (CODUTI, PASSWORD_HASH, MUST_CHANGE, FAILED_COUNT, CHANGED_AT)
                        VALUES (:code, :hash, :must, 0, CURRENT_TIMESTAMP)""")
                .param("code", c.userCode())
                .param("hash", c.passwordHash())
                .param("must", c.mustChange() ? "Y" : "N")
                .update();
    }
}
