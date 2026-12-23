package org.altbankapi.k48.security.auth;

import org.altbankapi.k48.common.dto.exception.InvalidRequestException;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

/** Length matters more than character classes. bcrypt accepts at most 72 bytes. */
@Component
public class PasswordPolicy {

    static final int MIN_LENGTH = 12;
    static final int MAX_BYTES = 72;

    public void check(String userCode, String current, String proposed) {
        if (proposed == null || proposed.length() < MIN_LENGTH
                || proposed.getBytes(StandardCharsets.UTF_8).length > MAX_BYTES) {
            throw new InvalidRequestException(
                    "The new password needs " + MIN_LENGTH + " characters or more, and at most " + MAX_BYTES + " bytes");
        }
        if (proposed.equals(current)) {
            throw new InvalidRequestException("The new password must differ from the current one");
        }
        if (proposed.toUpperCase(Locale.ROOT).contains(userCode) || proposed.chars().distinct().count() < 5) {
            throw new InvalidRequestException("The new password is too easy to guess");
        }
    }
}
