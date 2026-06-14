package com.product.clienthttp.dto.response;

import java.util.List;

public record InternalPageResponse<T>(
    List<T> content,
    int page,
    int size,
    long totalElements,
    int totalPages,
    boolean hasNext
) {
    public InternalPageResponse {
        content = List.copyOf(content);
    }
}
