package com.incidentplatform.common.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/system")
@Tag(name = "SystemInfo", description = "Platform status and metadata")
public class SystemInfoController {

    private final String applicationName;
    private final String applicationVersion;
    private final Environment environment;

    public SystemInfoController(
            @Value("${spring.application.name}") String applicationName,
            @Value("${app.version:0.1.0-SNAPSHOT}") String applicationVersion,
            Environment environment
    ) {
        this.applicationName = applicationName;
        this.applicationVersion = applicationVersion;
        this.environment = environment;
    }

    @GetMapping("/info")
    @Operation(summary = "Get platform metadata and active profiles")
    public SystemInfoResponse getInfo() {
        List<String> profiles = Arrays.asList(environment.getActiveProfiles());
        return new SystemInfoResponse(
                applicationName,
                applicationVersion,
                profiles.isEmpty() ? List.of("default") : profiles,
                Instant.now()
        );
    }

    public record SystemInfoResponse(
            String name,
            String version,
            List<String> activeProfiles,
            Instant serverTime
    ) {
    }
}