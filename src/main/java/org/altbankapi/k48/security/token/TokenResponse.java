package org.altbankapi.k48.security.token;

public record TokenResponse(String accessToken, String tokenType, long expiresInSeconds, String refreshToken,
        boolean passwordChangeRequired) {

    /** Keeps tokens out of logs if this object is ever printed. */
    @Override
    public String toString() {
        return "TokenResponse[***]";
    }
}
