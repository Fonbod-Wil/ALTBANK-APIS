package org.altbankapi.k48.security.admin;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.web.ApiResponse;
import org.altbankapi.k48.security.auth.AuthService;
import org.altbankapi.k48.security.authz.BranchGuard;
import org.altbankapi.k48.security.authz.SharedData;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Head-office ADMIN only: a branch admin must not be able to take over a head-office account. */
@SharedData
@RestController
@RequestMapping("/api/v1/admin/users/{userCode}")
@PreAuthorize("hasRole('ADMIN') and @branchGuard.hasAllBranches()")
@RequiredArgsConstructor
public class SecurityAdminController {

    private final AuthService auth;

    public record TemporaryPassword(String temporaryPassword) {
        @Override
        public String toString() {
            return "TemporaryPassword[***]";
        }
    }

    @PostMapping("/password")
    public ResponseEntity<ApiResponse<TemporaryPassword>> resetPassword(@PathVariable String userCode,
            @AuthenticationPrincipal Jwt admin, HttpServletRequest request) {
        String password = auth.issueTemporaryPassword(userCode, admin.getSubject(), request.getRemoteAddr());
        return ResponseEntity.ok().cacheControl(CacheControl.noStore())
                .body(ApiResponse.ok(new TemporaryPassword(password)));
    }

    @PostMapping("/unlock")
    public ApiResponse<Void> unlock(@PathVariable String userCode, @AuthenticationPrincipal Jwt admin,
            HttpServletRequest request) {
        auth.unlock(userCode, admin.getSubject(), request.getRemoteAddr());
        return ApiResponse.ok(null);
    }

    @DeleteMapping("/sessions")
    public ApiResponse<Void> endSessions(@PathVariable String userCode, @AuthenticationPrincipal Jwt admin,
            HttpServletRequest request) {
        auth.endSessions(userCode, admin.getSubject(), request.getRemoteAddr());
        return ApiResponse.ok(null);
    }
}
