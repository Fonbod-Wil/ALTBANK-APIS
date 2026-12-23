package org.altbankapi.k48.common.web;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.slf4j.MDC;

import java.time.Instant;

/** Single envelope for every endpoint, success or failure. Paged data is your PageResponse inside {@code data}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(boolean success, T data, ApiError error, String correlationId, Instant timestamp) {

    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, data, null, currentId(), Instant.now());
    }

    public static ApiResponse<Void> failure(ApiError error) {
        return new ApiResponse<>(false, null, error, currentId(), Instant.now());
    }

    private static String currentId() {
        return MDC.get(CorrelationIdFilter.MDC_KEY);
    }
}
