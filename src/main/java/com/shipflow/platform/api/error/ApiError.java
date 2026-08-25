package com.shipflow.platform.api.error;

import java.time.Instant;
import java.util.Map;

public record ApiError(String code, String message, String traceId, Instant timestamp, Map<String, String> fields) {
}
