package org.altbankapi.k48.common.exception;

/** Compatibility exception type used by service classes. */
public class InvalidRequestException extends org.altbankapi.k48.common.dto.exception.InvalidRequestException {

    public InvalidRequestException(String message) {
        super(message);
    }
}
