package com.product.port;

import java.util.List;

public record PageResult<T>(
    List<T> content,
    int page,
    int size,
    long totalElements
) {
    public PageResult {
        content = List.copyOf(content);
    }

    public int totalPages() {
        if (size <= 0) {
            return 0;
        }

        return (int) Math.ceil((double) totalElements / size);
    }

    public boolean hasNext() {
        return page < totalPages();
    }
}
