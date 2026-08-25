package com.shipflow.platform.api;

import java.time.Instant;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/platform", produces = MediaType.APPLICATION_JSON_VALUE)
class PlatformController {

    @GetMapping
    PlatformStatusResponse status() {
        return new PlatformStatusResponse("ShipFlow", "0.1.0-SNAPSHOT", Instant.now());
    }
}
