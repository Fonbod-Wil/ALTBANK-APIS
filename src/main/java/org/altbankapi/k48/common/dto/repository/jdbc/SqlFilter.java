package org.altbankapi.k48.common.dto.repository.jdbc;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Builds the WHERE clause and named parameters of a JdbcClient query.
 *
 * <p>Same semantics as {@code SpecBuilder}: optional criteria are skipped when the value is null or
 * blank; mandatory keys use {@link #eqRequired}. Column names are <b>developer constants</b> and are
 * concatenated into the SQL text; values are <b>always</b> bound as named parameters, never
 * concatenated.
 */
public final class SqlFilter {

    private final List<String> conditions = new ArrayList<>();
    private final Map<String, Object> params = new LinkedHashMap<>();
    private int counter;

    private SqlFilter() {
    }

    public static SqlFilter create() {
        return new SqlFilter();
    }

    /** {@code COLUMN = :value}; skipped when the value is null or blank. */
    public SqlFilter eq(String column, Object value) {
        Object v = normalise(value);
        if (v != null) {
            String p = bind(v);
            conditions.add(column + " = :" + p);
        }
        return this;
    }

    /** Same as {@link #eq} but a null or blank value is a programming error. */
    public SqlFilter eqRequired(String column, Object value) {
        Object v = normalise(value);
        if (v == null) {
            throw new IllegalArgumentException("A value is required for key column '" + column + "'");
        }
        conditions.add(column + " = :" + bind(v));
        return this;
    }

    /** {@code (C1 = :v OR C2 = :v ...)}; skipped when the value is null or blank. */
    public SqlFilter eqAny(Object value, String... columns) {
        Object v = normalise(value);
        if (v != null) {
            String p = bind(v);
            List<String> alternatives = new ArrayList<>();
            for (String column : columns) {
                alternatives.add(column + " = :" + p);
            }
            conditions.add("(" + String.join(" OR ", alternatives) + ")");
        }
        return this;
    }

    /** Case-insensitive "contains" on one or several columns (OR); wildcards typed by the caller match literally. */
    public SqlFilter containsIgnoreCase(String value, String... columns) {
        Object v = normalise(value);
        if (v != null) {
            String p = bind("%" + escapeLike(v.toString().toUpperCase(Locale.ROOT)) + "%");
            List<String> alternatives = new ArrayList<>();
            for (String column : columns) {
                alternatives.add("UPPER(" + column + ") LIKE :" + p + " ESCAPE '\\'");
            }
            conditions.add("(" + String.join(" OR ", alternatives) + ")");
        }
        return this;
    }

    /** Inclusive calendar-day range: {@code COLUMN >= from 00:00} and {@code COLUMN < (to + 1 day) 00:00}. */
    public SqlFilter dateRange(String column, LocalDate from, LocalDate to) {
        if (from != null) {
            conditions.add(column + " >= :" + bind(from.atStartOfDay()));
        }
        if (to != null) {
            conditions.add(column + " < :" + bind(to.plusDays(1).atStartOfDay()));
        }
        return this;
    }

    /** Exact timestamp match (used for composite keys that contain a date). */
    public SqlFilter eqTimestamp(String column, LocalDateTime value) {
        if (value != null) {
            conditions.add(column + " = :" + bind(value));
        }
        return this;
    }

    /** A fixed, parameter-free condition written by the developer, for example {@code "DATERETOURCHQ IS NOT NULL"}. */
    public SqlFilter fixed(String condition) {
        conditions.add(condition);
        return this;
    }

    /** {@code " WHERE a AND b"}, or an empty string when no condition was added. */
    public String whereClause() {
        return conditions.isEmpty() ? "" : " WHERE " + String.join(" AND ", conditions);
    }

    /** Named parameters to bind, in insertion order. */
    public Map<String, Object> params() {
        return params;
    }

    private String bind(Object value) {
        String name = "p" + (++counter);
        params.put(name, value);
        return name;
    }

    private static Object normalise(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof String s) {
            String trimmed = s.trim();
            return trimmed.isEmpty() ? null : trimmed;
        }
        return value;
    }

    static String escapeLike(String s) {
        return s.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }
}
