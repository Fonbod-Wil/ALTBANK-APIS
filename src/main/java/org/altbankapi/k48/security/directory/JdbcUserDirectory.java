package org.altbankapi.k48.security.directory;

import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.security.authz.BranchGuard;
import org.altbankapi.k48.security.authz.Role;
import org.altbankapi.k48.security.config.SecurityProperties;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

/**
 * Reads UTILISATEUR and TBLPROFIL_UTI. Read only; MOTPASSE is never selected.
 *
 * <p>Note: roles and branches are combined over all of a user's profiles. A profile giving ADMIN in
 * one branch and another giving STAFF elsewhere yields both roles for both branches.
 */
@Component
@RequiredArgsConstructor
public class JdbcUserDirectory implements UserDirectory {

    private static final String USER_SQL = """
        SELECT NOM, SUSPENDU, DTEDEBSUSPENSION, DTEFINSUSPENSION
          FROM ALTBANK.UTILISATEUR
         WHERE CODUTI = :code""";

    private static final String PROFILE_SQL = """
        SELECT CODPROFIL, CODAGE
          FROM ALTBANK.TBLPROFIL_UTI
         WHERE CODUTI = :code""";

    private final JdbcClient jdbc;
    private final SecurityProperties properties;
    private final Clock clock;

    private record UserRow(String name, boolean suspended) {
    }

    private record ProfileRow(String profile, String branch) {
    }

    @Override
    public Optional<BankIdentity> findActive(String userCode) {
        Optional<UserRow> user = jdbc.sql(USER_SQL).param("code", userCode)
                .query((rs, n) -> new UserRow(rs.getString("NOM"), suspended(rs.getString("SUSPENDU"),
                        rs.getTimestamp("DTEDEBSUSPENSION"), rs.getTimestamp("DTEFINSUSPENSION"))))
                .optional();
        if (user.isEmpty() || user.get().suspended()) {
            return Optional.empty();
        }
        List<ProfileRow> profiles = jdbc.sql(PROFILE_SQL).param("code", userCode)
                .query((rs, n) -> new ProfileRow(trim(rs.getString("CODPROFIL")), trim(rs.getString("CODAGE"))))
                .list();

        Set<Role> roles = EnumSet.noneOf(Role.class);
        Set<String> branches = new TreeSet<>();
        for (ProfileRow row : profiles) {
            boolean mapped = false;
            for (var entry : properties.roleProfiles().entrySet()) {
                if (entry.getValue().contains(row.profile())) {
                    roles.add(entry.getKey());
                    mapped = true;
                }
            }
            if (mapped) {
                branches.add(properties.allBranchesProfiles().contains(row.profile())
                        ? BranchGuard.ALL : row.branch());
            }
        }
        for (SecurityProperties.Grant grant : properties.grants()) {
            if (grant.userCode().equalsIgnoreCase(userCode)) {
                if (grant.roles() != null) {
                    roles.addAll(grant.roles());
                }
                if (grant.branches() != null) {
                    branches.addAll(grant.branches());
                }
            }
        }
        branches.remove(null);
        return roles.isEmpty() ? Optional.empty()
                : Optional.of(new BankIdentity(userCode, user.get().name(), roles, branches));
    }

    /** Fails closed: any flag other than 'N', or a suspension window covering now. */
    private boolean suspended(String flag, Timestamp from, Timestamp to) {
        if (flag != null && !flag.isBlank() && !"N".equalsIgnoreCase(flag.trim())) {
            return true;
        }
        if (from == null) {
            return false;
        }
        LocalDateTime now = LocalDateTime.ofInstant(clock.instant(), java.time.ZoneId.systemDefault());
        // DTEFINSUSPENSION is a date: the whole last day is included.
        return !now.isBefore(from.toLocalDateTime())
                && (to == null || now.isBefore(to.toLocalDateTime().toLocalDate().plusDays(1).atStartOfDay()));
    }

    private static String trim(String value) {
        return value == null ? null : value.trim();
    }
}
