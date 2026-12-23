package org.altbankapi.k48.security.authz;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Branch checks for code that only learns the branch later, such as a request body or a loaded
 * record: {@code branchGuard.require(account.getCodage())}. Without a token, everything is refused.
 */
@Component
public class BranchGuard {

    public static final String ALL = "*";

    public boolean hasAllBranches() {
        return branches().contains(ALL);
    }

    public boolean allows(String branchCode) {
        List<String> branches = branches();
        return branches.contains(ALL) || (branchCode != null && branches.contains(branchCode));
    }

    public void require(String branchCode) {
        if (!allows(branchCode)) {
            throw new AccessDeniedException("Branch not allowed");
        }
    }

    public void requireAllBranches() {
        if (!hasAllBranches()) {
            throw new AccessDeniedException("Head-office access required");
        }
    }

    private static List<String> branches() {
        if (SecurityContextHolder.getContext().getAuthentication() instanceof JwtAuthenticationToken token) {
            List<String> claim = token.getToken().getClaimAsStringList("branches");
            return claim == null ? List.of() : claim;
        }
        return List.of();
    }
}
