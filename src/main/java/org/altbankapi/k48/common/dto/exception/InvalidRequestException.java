package org.altbankapi.k48.common.dto.exception;

/** The request is syntactically valid but a parameter value is not acceptable (maps to HTTP 400). */
public class InvalidRequestException extends ApiException {

    public InvalidRequestException(String message) {
        super("INVALID_REQUEST", message);
    }
}
