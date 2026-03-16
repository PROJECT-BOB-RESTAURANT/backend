package com.bob.backend.exception.api;

import java.time.Instant;

public record ApiEnvelope<T>(
        T data,
        Meta meta
) {

    public static <T> ApiEnvelope<T> of(T data) {
        return new ApiEnvelope<>(data, new Meta(null, Instant.now()));
    }

    public record Meta(String requestId, Instant timestamp) {}
}

