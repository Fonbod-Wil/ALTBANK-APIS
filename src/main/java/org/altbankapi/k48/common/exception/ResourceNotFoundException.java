package org.altbankapi.k48.common.exception;

/** Compatibility exception type used by service classes. */
public class ResourceNotFoundException extends org.altbankapi.k48.common.dto.exception.ResourceNotFoundException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resource, Object key) {
        super(resource, key);
    }
}
