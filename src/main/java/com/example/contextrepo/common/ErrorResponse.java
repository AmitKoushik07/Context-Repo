package com.example.contextrepo.common;

import java.time.Instant;
import java.util.List;

/** The error format returned by every endpoint. Reuse it for your own endpoints. */
public record ErrorResponse(
        Instant timestamp,
        int status,
        String error,
        String message,
        List<String> details) {
}
