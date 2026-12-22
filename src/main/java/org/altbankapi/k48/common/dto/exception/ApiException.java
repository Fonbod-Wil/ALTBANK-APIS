package org.altbankapi.k48.common.dto.exception;

import lombok.Getter;

/**
 * Base class of every business exception raised by the service layer.
 *
 * <p>The service layer never knows about HTTP: it throws one of the subclasses below and the global
 * exception handler (controller layer, next step) maps the {@link #getCode() code} to a status.
 */
@Getter
public abstract class ApiException extends RuntimeException {

    /** Stable machine-readable code returned to the client. */
    private final String code;

    protected ApiException(String code, String message) {
        super(message);
        this.code = code;
    }
}
