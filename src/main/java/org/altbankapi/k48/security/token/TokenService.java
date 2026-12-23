package org.altbankapi.k48.security.token;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.security.config.SecurityProperties;
import org.altbankapi.k48.security.directory.BankIdentity;
import org.altbankapi.k48.security.session.AuthSession;
import org.altbankapi.k48.security.session.SessionStore;
import org.springframework.security.oauth2.jose.jws.SignatureAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Clock;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** Short-lived signed access tokens, and single-use refresh tokens "sessionId.secret". */
@Component
@RequiredArgsConstructor
public class TokenService {

    private final JwtEncoder encoder;
    private final SessionStore sessions;
    private final SecurityProperties properties;
    private final Clock clock;
    private final SecureRandom random = new SecureRandom();

    public TokenResponse open(BankIdentity identity, boolean mustChangePassword) {
        Instant now = clock.instant();
        String sid = UUID.randomUUID().toString();
        String secret = secret();
        sessions.create(new AuthSession(sid, identity.userCode(), hash(secret), null,
                now.plus(properties.session().idleTimeout()),
                now.plus(properties.session().absoluteTimeout()), false));
        return response(identity, sid, secret, mustChangePassword);
    }

    /** The session behind a refresh token, if the token is current. Replaying a used token ends the session. */
    public Optional<AuthSession> verify(String refreshToken) {
        String[] parts = split(refreshToken);
        if (parts == null) {
            return Optional.empty();
        }
        Optional<AuthSession> found = sessions.find(parts[0]);
        if (found.isEmpty() || !found.get().isActive(clock.instant())) {
            return Optional.empty();
        }
        AuthSession session = found.get();
        String hash = hash(parts[1]);
        if (hash.equals(session.refreshHash())) {
            return found;
        }
        if (hash.equals(session.previousHash())) {
            sessions.revoke(session.id());
        }
        return Optional.empty();
    }

    public Optional<TokenResponse> rotate(AuthSession session, BankIdentity identity, boolean mustChangePassword) {
        String secret = secret();
        boolean rotated = sessions.rotate(session.id(), session.refreshHash(), hash(secret),
                clock.instant().plus(properties.session().idleTimeout()));
        if (!rotated) {
            // Two uses of the same token at once: treat as theft.
            sessions.revoke(session.id());
            return Optional.empty();
        }
        return Optional.of(response(identity, session.id(), secret, mustChangePassword));
    }

    private TokenResponse response(BankIdentity identity, String sid, String secret, boolean mustChange) {
        Instant now = clock.instant();
        SecurityProperties.Jwt jwt = properties.jwt();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(jwt.issuer())
                .audience(List.of(jwt.audience()))
                .subject(identity.userCode())
                .id(UUID.randomUUID().toString())
                .issuedAt(now)
                .expiresAt(now.plus(jwt.accessTokenTtl()))
                .claim("sid", sid)
                // No role until the password has been changed.
                .claim("roles", mustChange ? List.of() : identity.roles().stream().map(Enum::name).toList())
                .claim("branches", mustChange ? List.of() : List.copyOf(identity.branches()))
                .build();
        String access = encoder.encode(JwtEncoderParameters.from(
                JwsHeader.with(SignatureAlgorithm.RS256).build(), claims)).getTokenValue();
        return new TokenResponse(access, "Bearer", jwt.accessTokenTtl().toSeconds(), sid + "." + secret,
                mustChange);
    }

    private String secret() {
        byte[] bytes = new byte[32];
        random.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private static String[] split(String token) {
        if (token == null || token.length() > 200) {
            return null;
        }
        String[] parts = token.split("\\.", -1);
        return parts.length == 2 && !parts[0].isEmpty() && !parts[1].isEmpty() ? parts : null;
    }

    private static String hash(String secret) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                    .digest(secret.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException(ex);
        }
    }
}
