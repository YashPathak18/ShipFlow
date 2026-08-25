package com.shipflow.platform.api;

import java.time.Instant;

public record PlatformStatusResponse(String name, String version, Instant timestamp) {
}
