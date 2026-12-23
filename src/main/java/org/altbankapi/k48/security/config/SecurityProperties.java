package org.altbankapi.k48.security.config;

import org.altbankapi.k48.security.authz.Role;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.core.io.Resource;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Everything tunable about security, under {@code altbank.security}. */
@ConfigurationProperties(prefix = "altbank.security")
public record SecurityProperties(
        @DefaultValue Jwt jwt,
        @DefaultValue Session session,
        @DefaultValue Lockout lockout,
        /* Which ALTBANK profile codes (TBLPROFIL.CODPROFIL) give which API role. */
        Map<Role, List<String>> roleProfiles,
        /* Profiles that may see every branch (head office). */
        List<String> allBranchesProfiles,
        /* Extra rights per user, for development and break-glass accounts. */
        List<Grant> grants,
        /* First passwords, inserted at startup only when the user has none. */
        List<Bootstrap> bootstrap,
        List<String> corsAllowedOrigins,
        @DefaultValue("false") boolean exposeApiDocs) {

    public SecurityProperties {
        roleProfiles = roleProfiles == null ? Map.of() : roleProfiles;
        allBranchesProfiles = allBranchesProfiles == null ? List.of() : allBranchesProfiles;
        grants = grants == null ? List.of() : grants;
        bootstrap = bootstrap == null ? List.of() : bootstrap;
        corsAllowedOrigins = corsAllowedOrigins == null ? List.of() : corsAllowedOrigins;
    }

    public record Jwt(
            @DefaultValue("altbank-api") String issuer,
            @DefaultValue("altbank-api") String audience,
            @DefaultValue("10m") Duration accessTokenTtl,
            /* PEM, PKCS#8. */
            Resource privateKey,
            /* PEM, X.509. */
            Resource publicKey,
            /* Development only: a new key pair at each start. */
            @DefaultValue("false") boolean allowEphemeralKey) {
    }

    public record Session(
            @DefaultValue("30m") Duration idleTimeout,
            @DefaultValue("10h") Duration absoluteTimeout) {
    }

    public record Lockout(
            @DefaultValue("5") int maxAttempts,
            @DefaultValue("15m") Duration duration,
            /* Login and refresh calls allowed per client address per minute. */
            @DefaultValue("20") int requestsPerMinutePerIp) {

        public Lockout {
            if (maxAttempts < 2) {
                throw new IllegalArgumentException("altbank.security.lockout.max-attempts must be at least 2");
            }
        }
    }

    public record Grant(String userCode, Set<Role> roles, Set<String> branches) {
    }

    public record Bootstrap(String userCode, String passwordHash) {
    }
}
