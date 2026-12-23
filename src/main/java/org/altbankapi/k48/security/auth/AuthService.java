package org.altbankapi.k48.security.auth;

import org.altbankapi.k48.security.config.SecurityProperties;
import org.altbankapi.k48.security.credential.Credential;
import org.altbankapi.k48.security.credential.CredentialStore;
import org.altbankapi.k48.security.directory.BankIdentity;
import org.altbankapi.k48.security.directory.UserDirectory;
import org.altbankapi.k48.security.session.AuthSession;
import org.altbankapi.k48.security.session.SessionStore;
import org.altbankapi.k48.security.token.TokenResponse;
import org.altbankapi.k48.security.token.TokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Clock;
import java.util.Base64;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuthService {

    private final CredentialStore credentials;
    private final UserDirectory directory;
    private final SessionStore sessions;
    private final TokenService tokens;
    private final PasswordEncoder encoder;
    private final PasswordPolicy policy;
    private final SecurityAudit audit;
    private final SecurityProperties properties;
    private final Clock clock;
    /** Checked for unknown users so that they take as long as known ones. */
    private final String dummyHash;

    public AuthService(CredentialStore credentials, UserDirectory directory, SessionStore sessions,
            TokenService tokens, PasswordEncoder encoder, PasswordPolicy policy, SecurityAudit audit,
            SecurityProperties properties, Clock clock) {
        this.credentials = credentials;
        this.directory = directory;
        this.sessions = sessions;
        this.tokens = tokens;
        this.encoder = encoder;
        this.policy = policy;
        this.audit = audit;
        this.properties = properties;
        this.clock = clock;
        this.dummyHash = encoder.encode(UUID.randomUUID().toString());
    }

    public TokenResponse login(String userCode, String password, String ip) {
        String code = normalise(userCode);
        Credential credential = authenticate(code, password, ip);
        BankIdentity identity = directory.findActive(code).orElseThrow(() -> refused("LOGIN_NOT_ALLOWED", code, ip));
        audit.record("LOGIN_OK", code, ip);
        return tokens.open(identity, credential.mustChange());
    }

    /** Suspension, profile changes and forced password changes take effect here. */
    public TokenResponse refresh(String refreshToken, String ip) {
        AuthSession session = tokens.verify(refreshToken).orElseThrow(() -> refused("REFRESH_REJECTED", null, ip));
        String code = session.userCode();
        Optional<BankIdentity> identity = directory.findActive(code);
        Optional<Credential> credential = credentials.find(code);
        if (identity.isEmpty() || credential.isEmpty()) {
            sessions.revoke(session.id());
            throw refused("REFRESH_NOT_ALLOWED", code, ip);
        }
        return tokens.rotate(session, identity.get(), credential.get().mustChange())
                .orElseThrow(() -> refused("REFRESH_REUSED", code, ip));
    }

    public void logout(String sessionId, String userCode, String ip) {
        sessions.revoke(sessionId);
        audit.record("LOGOUT", userCode, ip);
    }

    /** Ends every session of the user, including the current one. */
    public void changePassword(String userCode, String currentPassword, String newPassword, String ip) {
        authenticate(userCode, currentPassword, ip);
        policy.check(userCode, currentPassword, newPassword);
        credentials.save(new Credential(userCode, encoder.encode(newPassword), false));
        sessions.revokeAllForUser(userCode);
        audit.record("PASSWORD_CHANGED", userCode, ip);
    }

    /** Creates or resets an API password. Returns it once; it must be changed at first login. */
    public String issueTemporaryPassword(String userCode, String adminCode, String ip) {
        String code = normalise(userCode);
        if (code.equals(adminCode)) {
            throw new org.altbankapi.k48.common.dto.exception.BusinessRuleException(
                    "Change your own password with /auth/password");
        }
        if (directory.findActive(code).isEmpty()) {
            throw new org.altbankapi.k48.common.dto.exception.ResourceNotFoundException("Active API user", code);
        }
        byte[] bytes = new byte[18];
        new SecureRandom().nextBytes(bytes);
        String password = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        credentials.save(new Credential(code, encoder.encode(password), true));
        sessions.revokeAllForUser(code);
        audit.record("PASSWORD_ISSUED_FOR_" + code, adminCode, ip);
        return password;
    }

    public void unlock(String userCode, String adminCode, String ip) {
        String code = normalise(userCode);
        credentials.resetAttempts(code);
        audit.record("UNLOCKED_" + code, adminCode, ip);
    }

    public void endSessions(String userCode, String adminCode, String ip) {
        String code = normalise(userCode);
        sessions.revokeAllForUser(code);
        audit.record("SESSIONS_ENDED_FOR_" + code, adminCode, ip);
    }

    private Credential authenticate(String code, String password, String ip) {
        Optional<Credential> found = credentials.find(code);
        boolean allowed = found.isPresent() && credentials.tryAttempt(code,
                properties.lockout().maxAttempts(), properties.lockout().duration(), clock.instant());
        boolean matches = encoder.matches(password, allowed ? found.get().passwordHash() : dummyHash);
        if (!allowed || !matches) {
            throw refused(found.isPresent() && !allowed ? "LOGIN_LOCKED" : "LOGIN_FAILED", code, ip);
        }
        credentials.resetAttempts(code);
        return found.get();
    }

    private AuthExceptions.Unauthorized refused(String event, String userCode, String ip) {
        audit.record(event, userCode, ip);
        return new AuthExceptions.Unauthorized();
    }

    private static String normalise(String userCode) {
        return userCode == null ? "" : userCode.trim().toUpperCase(Locale.ROOT);
    }
}
