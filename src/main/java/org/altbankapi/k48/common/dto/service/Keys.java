package org.altbankapi.k48.common.dto.service;

import org.altbankapi.k48.common.exception.InvalidRequestException;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Small guards shared by every service. They fail fast with a 400-style error so that a missing key
 * can never silently widen a query to a whole table.
 */
public final class Keys {

    private Keys() {
    }

    /** Returns the trimmed value, or throws when it is null or blank. */
    public static String require(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new InvalidRequestException("'" + name + "' is required");
        }
        return value.trim();
    }

    /** Returns the value, or throws when it is null. */
    public static <T> T require(T value, String name) {
        if (value == null) {
            throw new InvalidRequestException("'" + name + "' is required");
        }
        return value;
    }

    /** Start of the calendar day (inclusive lower bound of a day range). */
    public static LocalDateTime startOf(LocalDate day) {
        return day.atStartOfDay();
    }

    /** Start of the NEXT calendar day (exclusive upper bound of an inclusive day range). */
    public static LocalDateTime endExclusive(LocalDate day) {
        return day.plusDays(1).atStartOfDay();
    }

    /** Rejects a period whose end is before its start. */
    public static void requirePeriod(LocalDate from, LocalDate to) {
        require(from, "from");
        require(to, "to");
        if (to.isBefore(from)) {
            throw new InvalidRequestException("'to' must not be before 'from'");
        }
    }
}
