package org.altbankapi.k48.security.authz;

/** API roles. ALTBANK profiles are mapped to them in configuration. */
public enum Role {
    ADMIN,
    STAFF,
    /** Read only. */
    AUDITOR
}
