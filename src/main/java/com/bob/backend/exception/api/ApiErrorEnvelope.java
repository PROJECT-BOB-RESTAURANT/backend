package com.bob.backend.exception.api;

import java.time.Instant;
import java.util.List;

public record ApiErrorEnvelope(
        ApiError error,
        ApiEnvelope.Meta meta
) {
    public static ApiErrorEnvelope of(String code, String message, List<ApiError.Detail> details) {
        return new ApiErrorEnvelope(
                new ApiError(code, message, details),
                new ApiEnvelope.Meta(null, Instant.now())
        );
    }
}

