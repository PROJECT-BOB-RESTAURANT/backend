package com.bob.backend.exception.api;

import java.util.List;

public record ApiError(
        String code,
        String message,
        List<Detail> details
) {
    public record Detail(String field, String issue) {}
}

