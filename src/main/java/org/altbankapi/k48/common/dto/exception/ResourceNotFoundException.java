package org.altbankapi.k48.common.dto.exception;

/** The requested record does not exist (maps to HTTP 404). */
public class ResourceNotFoundException extends ApiException {

    public ResourceNotFoundException(String message) {
        super("NOT_FOUND", message);
    }

    /** {@code new ResourceNotFoundException("Account", "0012345/GNF/001")} gives "Account '0012345/GNF/001' not found". */
    public ResourceNotFoundException(String resource, Object key) {
        super("NOT_FOUND", resource + " '" + key + "' not found");
    }
}
