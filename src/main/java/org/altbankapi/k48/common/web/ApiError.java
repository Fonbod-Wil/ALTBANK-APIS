package org.altbankapi.k48.common.web;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ApiError(String code, String message, List<Violation> violations) {

    /** The rejected value is deliberately left out: it may be client data. */
    public record Violation(String field, String message) {
    }
}
