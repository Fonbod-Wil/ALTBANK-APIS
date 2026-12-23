package org.altbankapi.k48.security.auth;

import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.web.ApiResponse;
import org.altbankapi.k48.security.authz.SharedData;
import org.altbankapi.k48.security.token.TokenResponse;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@SharedData
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService auth;
    private final RequestThrottle throttle;

    public record LoginRequest(@NotBlank @Size(max = 4) String userCode, @NotBlank @Size(max = 100) String password) {
        @Override
        public String toString() {
            return "LoginRequest[***]";
        }
    }

    public record RefreshRequest(@NotBlank @Size(max = 200) String refreshToken) {
        @Override
        public String toString() {
            return "RefreshRequest[***]";
        }
    }

    public record ChangePasswordRequest(@NotBlank @Size(max = 100) String currentPassword,
            @NotBlank @Size(max = 100) String newPassword) {
        @Override
        public String toString() {
            return "ChangePasswordRequest[***]";
        }
    }

    public record CurrentUser(String userCode, List<String> roles, List<String> branches) {
    }

    @SecurityRequirements
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<TokenResponse>> login(@Valid @RequestBody LoginRequest body,
            HttpServletRequest request) {
        throttle.check(request.getRemoteAddr());
        return noStore(auth.login(body.userCode(), body.password(), request.getRemoteAddr()));
    }

    @SecurityRequirements
    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<TokenResponse>> refresh(@Valid @RequestBody RefreshRequest body,
            HttpServletRequest request) {
        throttle.check(request.getRemoteAddr());
        return noStore(auth.refresh(body.refreshToken(), request.getRemoteAddr()));
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout(@AuthenticationPrincipal Jwt jwt, HttpServletRequest request) {
        auth.logout(jwt.getClaimAsString("sid"), jwt.getSubject(), request.getRemoteAddr());
        return ApiResponse.ok(null);
    }

    @PostMapping("/password")
    public ApiResponse<Void> changePassword(@AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody ChangePasswordRequest body, HttpServletRequest request) {
        throttle.check(request.getRemoteAddr());
        auth.changePassword(jwt.getSubject(), body.currentPassword(), body.newPassword(), request.getRemoteAddr());
        return ApiResponse.ok(null);
    }

    @GetMapping("/me")
    public ApiResponse<CurrentUser> me(@AuthenticationPrincipal Jwt jwt) {
        return ApiResponse.ok(new CurrentUser(jwt.getSubject(), jwt.getClaimAsStringList("roles"),
                jwt.getClaimAsStringList("branches")));
    }

    private static ResponseEntity<ApiResponse<TokenResponse>> noStore(TokenResponse token) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(ApiResponse.ok(token));
    }
}
