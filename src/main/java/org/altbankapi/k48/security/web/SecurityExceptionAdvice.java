package org.altbankapi.k48.security.web;

import org.altbankapi.k48.common.web.ApiError;
import org.altbankapi.k48.common.web.ApiResponse;
import org.altbankapi.k48.common.web.ErrorCode;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

/**
 * Refusals raised inside a controller call (@PreAuthorize, branch checks). Without this, the
 * catch-all in GlobalExceptionHandler would answer 500.
 */
@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class SecurityExceptionAdvice {

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Void>> denied(AccessDeniedException ex) {
        ErrorCode code = ErrorCode.FORBIDDEN;
        return ResponseEntity.status(code.status())
                .body(ApiResponse.failure(new ApiError(code.name(), code.defaultMessage(), List.of())));
    }
}
