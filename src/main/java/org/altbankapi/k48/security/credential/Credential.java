package org.altbankapi.k48.security.credential;

/** The API's own password record. It is unrelated to UTILISATEUR.MOTPASSE. */
public record Credential(String userCode, String passwordHash, boolean mustChange) {
}
