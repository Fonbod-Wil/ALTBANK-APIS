package org.altbankapi.k48.common.web;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.altbankapi.k48.common.dto.exception.ApiException;
import org.altbankapi.k48.common.logging.DataMasker;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.TransientDataAccessException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.CannotCreateTransactionException;
import org.springframework.validation.FieldError;
import org.springframework.validation.method.ParameterErrors;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestValueException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.ArrayList;
import java.util.List;

/** Turns every exception raised inside a controller call into the ApiResponse envelope. */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    /** Your service exceptions. Messages are masked because some of them carry account numbers. */
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiResponse<Void>> handleApi(ApiException ex) {
        ErrorCode code = ErrorCode.fromApiCode(ex.getCode());
        log.warn("Request rejected: {} {}", code, ex.getMessage());
        return respond(code, DataMasker.mask(ex.getMessage()), List.of());
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleConstraint(ConstraintViolationException ex) {
        List<ApiError.Violation> violations = ex.getConstraintViolations().stream()
                .map(v -> new ApiError.Violation(v.getPropertyPath().toString(), v.getMessage()))
                .toList();
        return respond(ErrorCode.VALIDATION_FAILED, violations);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleIntegrity(DataIntegrityViolationException ex) {
        log.warn("Data integrity violation", ex);
        return respond(ErrorCode.CONFLICT, List.of());
    }

    @ExceptionHandler({DataAccessResourceFailureException.class, TransientDataAccessException.class,
            CannotCreateTransactionException.class})
    public ResponseEntity<ApiResponse<Void>> handleDatabaseDown(Exception ex) {
        log.error("Database unavailable", ex);
        return respond(ErrorCode.SERVICE_UNAVAILABLE, List.of());
    }

    /** Last resort: log the detail, tell the client nothing about the inside. */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleUnexpected(Exception ex) {
        log.error("Unhandled error", ex);
        return respond(ErrorCode.INTERNAL_ERROR, List.of());
    }

    /** {@code @Valid} on a request body or a filter object. */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        List<ApiError.Violation> violations = ex.getBindingResult().getFieldErrors().stream()
                .map(GlobalExceptionHandler::violation)
                .toList();
        return validation(ex, violations, headers, status, request);
    }

    /** Constraints written directly on controller parameters. */
    @Override
    protected ResponseEntity<Object> handleHandlerMethodValidationException(HandlerMethodValidationException ex,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        List<ApiError.Violation> violations = new ArrayList<>();
        ex.getParameterValidationResults().forEach(result -> {
            if (result instanceof ParameterErrors errors) {
                errors.getFieldErrors().forEach(e -> violations.add(violation(e)));
            } else {
                String name = result.getMethodParameter().getParameterName();
                result.getResolvableErrors().forEach(e ->
                        violations.add(new ApiError.Violation(name, e.getDefaultMessage())));
            }
        });
        return validation(ex, violations, headers, status, request);
    }

    /** All other Spring MVC errors (bad JSON, missing header, wrong method...) pass through here. */
    @Override
    protected ResponseEntity<Object> handleExceptionInternal(Exception ex, Object body,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        if (body instanceof ApiResponse<?>) {
            return super.handleExceptionInternal(ex, body, headers, status, request);
        }
        ErrorCode code = ErrorCode.fromStatus(status);
        // Only "missing value" messages are passed on: others can repeat what the caller typed.
        String message = ex instanceof MissingRequestValueException missing
                ? missing.getBody().getDetail()
                : code.defaultMessage();
        if (status.is5xxServerError()) {
            log.error("Request failed", ex);
        }
        ApiResponse<Void> envelope = ApiResponse.failure(new ApiError(code.name(), message, List.of()));
        return super.handleExceptionInternal(ex, envelope, headers, status, request);
    }

    private ResponseEntity<Object> validation(Exception ex, List<ApiError.Violation> violations,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        ErrorCode code = status.is4xxClientError() ? ErrorCode.VALIDATION_FAILED : ErrorCode.INTERNAL_ERROR;
        ApiResponse<Void> body = ApiResponse.failure(new ApiError(code.name(), code.defaultMessage(), violations));
        return handleExceptionInternal(ex, body, headers, status, request);
    }

    private static ApiError.Violation violation(FieldError error) {
        // A conversion failure message contains the raw value, so it is replaced.
        return new ApiError.Violation(error.getField(),
                error.isBindingFailure() ? "invalid value" : error.getDefaultMessage());
    }

    private static ResponseEntity<ApiResponse<Void>> respond(ErrorCode code, List<ApiError.Violation> violations) {
        return respond(code, code.defaultMessage(), violations);
    }

    private static ResponseEntity<ApiResponse<Void>> respond(ErrorCode code, String message,
            List<ApiError.Violation> violations) {
        return ResponseEntity.status(code.status())
                .body(ApiResponse.failure(new ApiError(code.name(), message, violations)));
    }
}
