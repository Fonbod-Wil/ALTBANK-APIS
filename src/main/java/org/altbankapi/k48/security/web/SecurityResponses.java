package org.altbankapi.k48.security.web;

import jakarta.servlet.http.HttpServletResponse;
import org.altbankapi.k48.common.web.ApiError;
import org.altbankapi.k48.common.web.ApiResponse;
import org.altbankapi.k48.common.web.ErrorCode;
import org.springframework.http.MediaType;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.util.List;

/** Writes your ApiResponse envelope from inside the filter chain. */
final class SecurityResponses {

    private SecurityResponses() {
    }

    static void write(HttpServletResponse response, JsonMapper json, ErrorCode code) throws IOException {
        response.setStatus(code.status().value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getOutputStream().write(json.writeValueAsBytes(
                ApiResponse.failure(new ApiError(code.name(), code.defaultMessage(), List.of()))));
    }
}
