package org.altbankapi.k48.common.dto.repository.spec;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
/**
 * Null-safe, fluent builder for JPA {@link Specification}s.
 *
 * <p>Every optional criterion is silently skipped when its value is {@code null} (or a blank
 * string), which is exactly the behaviour wanted for list endpoints whose query parameters are all
 * optional. Mandatory keys (an account number, a reference) must use {@link #eqRequired}, which
 * fails fast instead of silently widening the query to the whole table.
 *
 * <p>Attribute names are JPA attribute names of the entity (for example {@code "codage"}),
 * never request parameters: callers pass constants.
 */
public final class SpecBuilder<T> {

    private final List<Specification<T>> parts = new ArrayList<>();

    private SpecBuilder() {
    }

    public static <T> SpecBuilder<T> create() {
        return new SpecBuilder<>();
    }

    /** {@code attribute = value}; skipped when the value is null or blank. */
    public SpecBuilder<T> eq(String attribute, Object value) {
        Object v = normalise(value);
        if (v != null) {
            parts.add((root, query, cb) -> cb.equal(root.get(attribute), v));
        }
        return this;
    }

    /** Same as {@link #eq} but a null or blank value is a programming error, not "no filter". */
    public SpecBuilder<T> eqRequired(String attribute, Object value) {
        Object v = normalise(value);
        if (v == null) {
            throw new IllegalArgumentException("A value is required for key attribute '" + attribute + "'");
        }
        parts.add((root, query, cb) -> cb.equal(root.get(attribute), v));
        return this;
    }

    /** {@code (a1 = value OR a2 = value ...)}; skipped when the value is null or blank. */
    public SpecBuilder<T> eqAny(Object value, String... attributes) {
        Object v = normalise(value);
        if (v != null) {
            parts.add((root, query, cb) -> {
                Predicate[] alternatives = new Predicate[attributes.length];
                for (int i = 0; i < attributes.length; i++) {
                    alternatives[i] = cb.equal(root.get(attributes[i]), v);
                }
                return cb.or(alternatives);
            });
        }
        return this;
    }

    /**
     * Case-insensitive "contains" on one or several string attributes (OR between attributes).
     * LIKE wildcards typed by the caller are escaped, so they match literally.
     */
    public SpecBuilder<T> containsIgnoreCase(String value, String... attributes) {
        Object v = normalise(value);
        if (v != null) {
            String pattern = "%" + escapeLike(v.toString().toUpperCase(Locale.ROOT)) + "%";
            parts.add((root, query, cb) -> {
                Predicate[] alternatives = new Predicate[attributes.length];
                for (int i = 0; i < attributes.length; i++) {
                    alternatives[i] = cb.like(cb.upper(root.<String>get(attributes[i])), pattern, '\\');
                }
                return cb.or(alternatives);
            });
        }
        return this;
    }

    /**
     * Inclusive calendar-day range on a date/time attribute: {@code attribute >= from 00:00} and
     * {@code attribute < (to + 1 day) 00:00}. Either bound may be null (open-ended).
     */
    public SpecBuilder<T> dateRange(String attribute, LocalDate from, LocalDate to) {
        if (from != null) {
            LocalDateTime start = from.atStartOfDay();
            parts.add((root, query, cb) -> cb.greaterThanOrEqualTo(root.<LocalDateTime>get(attribute), start));
        }
        if (to != null) {
            LocalDateTime endExclusive = to.plusDays(1).atStartOfDay();
            parts.add((root, query, cb) -> cb.lessThan(root.<LocalDateTime>get(attribute), endExclusive));
        }
        return this;
    }

    /** AND of every criterion added so far; an empty builder yields "no restriction". */
    public Specification<T> build() {
        List<Specification<T>> snapshot = List.copyOf(parts);
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>(snapshot.size());
            for (Specification<T> part : snapshot) {
                Predicate predicate = part.toPredicate(root, query, cb);
                if (predicate != null) {
                    predicates.add(predicate);
                }
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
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
