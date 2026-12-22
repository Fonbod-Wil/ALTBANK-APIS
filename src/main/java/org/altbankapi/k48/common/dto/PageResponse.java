package org.altbankapi.k48.common.dto;

import java.util.List;
import java.util.function.Function;

import org.springframework.data.domain.Page;
import lombok.*;

/** Standard envelope for paginated list endpoints. */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {
    private List<T> content;
    private int page;
    private int size;
    private long totalElements;
    private int totalPages;

    public static <S, T> PageResponse<T> of(Page<S> source, Function<S, T> mapper) {
        Page<T> mapped = source.map(mapper);
        return PageResponse.<T>builder()
                .content(mapped.getContent())
                .page(mapped.getNumber())
                .size(mapped.getSize())
                .totalElements(mapped.getTotalElements())
                .totalPages(mapped.getTotalPages())
                .build();
    }
}
