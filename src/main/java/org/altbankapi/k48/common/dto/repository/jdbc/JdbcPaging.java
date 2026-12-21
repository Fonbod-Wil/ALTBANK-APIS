package org.altbankapi.k48.common.dto.repository.jdbc;

import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.jdbc.core.simple.JdbcClient;

/**
 * Pagination for the JdbcClient repositories (database views and tables without a primary key).
 *
 * <p>Oracle 12c+ syntax ({@code OFFSET ... ROWS FETCH NEXT ... ROWS ONLY}, available on Oracle 18c).
 * Sorting is restricted to a whitelist that maps API property names to column names, so a client can
 * never inject SQL through {@code ?sort=}.
 */
public final class JdbcPaging {

    private JdbcPaging() {
    }

    /** One page of rows, plus the total row count of the filtered query. */
    public static <T> Page<T> page(JdbcClient jdbc, String columns, String from, SqlFilter filter,
                                   Map<String, String> sortable, String defaultOrder,
                                   Pageable pageable, Class<T> type) {
        String where = filter.whereClause();
        String orderBy = orderBy(pageable.getSort(), sortable, defaultOrder);
        String select = "SELECT " + columns + " FROM " + from + where + orderBy;

        if (pageable.isUnpaged()) {
            List<T> all = jdbc.sql(select).params(filter.params()).query(type).list();
            return new PageImpl<>(all);
        }

        long total = jdbc.sql("SELECT COUNT(*) FROM " + from + where)
                .params(filter.params()).query(Long.class).single();
        if (total == 0 || pageable.getOffset() >= total) {
            return new PageImpl<>(List.of(), pageable, total);
        }
        List<T> content = jdbc.sql(select + " OFFSET :pgOffset ROWS FETCH NEXT :pgLimit ROWS ONLY")
                .params(filter.params())
                .param("pgOffset", pageable.getOffset())
                .param("pgLimit", pageable.getPageSize())
                .query(type)
                .list();
        return new PageImpl<>(content, pageable, total);
    }

    /** All rows of a small, bounded result (reference data, aggregates). */
    public static <T> List<T> list(JdbcClient jdbc, String columns, String from, SqlFilter filter,
                                   String order, Class<T> type) {
        String orderBy = (order == null || order.isBlank()) ? "" : " ORDER BY " + order;
        return jdbc.sql("SELECT " + columns + " FROM " + from + filter.whereClause() + orderBy)
                .params(filter.params()).query(type).list();
    }

    /**
     * Builds the ORDER BY clause: requested sort first (whitelisted), then {@code defaultOrder}
     * as a deterministic tie-breaker so that paging never repeats or skips rows.
     */
    static String orderBy(Sort sort, Map<String, String> sortable, String defaultOrder) {
        StringBuilder sb = new StringBuilder();
        if (sort != null && sort.isSorted()) {
            for (Sort.Order order : sort) {
                String column = sortable.get(order.getProperty());
                if (column == null) {
                    throw new IllegalArgumentException("Unsupported sort property '" + order.getProperty()
                            + "'. Allowed: " + new TreeSet<>(sortable.keySet()));
                }
                if (!sb.isEmpty()) {
                    sb.append(", ");
                }
                sb.append(column).append(order.isAscending() ? " ASC" : " DESC");
            }
        }
        if (defaultOrder != null && !defaultOrder.isBlank()) {
            if (!sb.isEmpty()) {
                sb.append(", ");
            }
            sb.append(defaultOrder);
        }
        return sb.isEmpty() ? "" : " ORDER BY " + sb;
    }
}
