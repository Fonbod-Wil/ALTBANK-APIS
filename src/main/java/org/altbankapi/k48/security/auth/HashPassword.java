package org.altbankapi.k48.security.auth;

import org.springframework.security.crypto.factory.PasswordEncoderFactories;

import java.io.Console;

/** Run this main method to get the value for DEV_PASSWORD_HASH (12 characters or more). */
public final class HashPassword {

    private HashPassword() {
    }

    public static void main(String[] args) {
        Console console = System.console();
        String password;
        if (console != null) {
            password = new String(console.readPassword("Password: "));
        } else {
            System.out.println("Password (visible in this window):");
            password = new java.util.Scanner(System.in).nextLine();
        }
        if (password.length() < PasswordPolicy.MIN_LENGTH) {
            throw new IllegalArgumentException("Use " + PasswordPolicy.MIN_LENGTH + " characters or more");
        }
        System.out.println(PasswordEncoderFactories.createDelegatingPasswordEncoder().encode(password));
    }
}
