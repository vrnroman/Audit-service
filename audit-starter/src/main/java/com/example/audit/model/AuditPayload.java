package com.example.audit.model;

import com.example.audit.util.JsonStringSerializer;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Map;

public record AuditPayload(
    @JsonSerialize(using = JsonStringSerializer.class)
    Map<String, Object> oldState,

    @JsonSerialize(using = JsonStringSerializer.class)
    Map<String, Object> newState
) {}
