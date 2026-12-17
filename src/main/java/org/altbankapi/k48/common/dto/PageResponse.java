package org.altbankapi.k48.common.dto;

import java.util.List;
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
}
