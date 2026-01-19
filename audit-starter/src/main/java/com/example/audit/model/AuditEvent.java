package com.example.audit.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.Instant;
import java.util.UUID;

public record AuditEvent(
    UUID eventId,
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    Instant timestamp,
    String traceId,
    String principal,
    String serviceName,
    String action,
    String resourceType,
    String resourceId,
    AuditPayload payload
) {}
