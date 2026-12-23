package org.altbankapi.k48.common.web;

import org.altbankapi.k48.common.exception.InvalidRequestException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.Set;
import java.util.TreeSet;

/** The only place where a controller builds a Pageable. */
public final class PageRequests {

    public static final String DEFAULT_PAGE = "0";
    public static final String DEFAULT_SIZE = "20";
    public static final int MAX_SIZE = 100;

    private PageRequests() {
    }

    /**
     * @param sort        "property" or "property,asc|desc"; may be null
     * @param allowed     properties the client may sort on
     * @param defaultSort tie-breaker so paging is stable. Pass Sort.unsorted() for the JdbcPaging
     *                    repositories, which already have their own default order.
     */
    public static Pageable of(int page, int size, String sort, Set<String> allowed, Sort defaultSort) {
        if (page < 0) {
            throw new InvalidRequestException("'page' must be 0 or more");
        }
        if (size < 1 || size > MAX_SIZE) {
            throw new InvalidRequestException("'size' must be between 1 and " + MAX_SIZE);
        }
        return PageRequest.of(page, size, parse(sort, allowed).and(defaultSort));
    }

    private static Sort parse(String sort, Set<String> allowed) {
        if (sort == null || sort.isBlank()) {
            return Sort.unsorted();
        }
        String[] parts = sort.split(",", -1);
        String property = parts[0].trim();
        String direction = parts.length > 1 ? parts[1].trim() : "asc";
        if (parts.length > 2 || !allowed.contains(property)
                || !(direction.equalsIgnoreCase("asc") || direction.equalsIgnoreCase("desc"))) {
            throw new InvalidRequestException("Invalid 'sort'. Allowed: " + new TreeSet<>(allowed)
                    + ", optionally followed by ,asc or ,desc");
        }
        return Sort.by(Sort.Direction.fromString(direction), property);
    }
}
