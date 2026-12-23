package org.altbankapi.k48.security.auth;

import org.altbankapi.k48.common.dto.exception.ApiException;

/** Failures handled by your GlobalExceptionHandler. */
public final class AuthExceptions {

    private AuthExceptions() {
    }

    /** One message for every cause, so callers cannot find out which user codes exist. */
    public static final class Unauthorized extends ApiException {
        public Unauthorized() {
            super("UNAUTHORIZED", "Invalid credentials or session");
        }
    }

    public static final class TooManyRequests extends ApiException {
        public TooManyRequests() {
            super("TOO_MANY_REQUESTS", "Too many attempts, try again later");
        }
    }
}
