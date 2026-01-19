package com.example.audit.util;

import com.example.audit.model.AuditPayload;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class JsonStringSerializerTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldSerializeMapToJsonString() throws Exception {
        Map<String, Object> oldState = new HashMap<>();
        oldState.put("key", "value");
        oldState.put("number", 123);

        Map<String, Object> nested = new HashMap<>();
        nested.put("deep", true);
        oldState.put("nested", nested);

        AuditPayload payload = new AuditPayload(oldState, null);

        String json = objectMapper.writeValueAsString(payload);

        // Deserialize to generic map to check types
        Map<String, Object> result = objectMapper.readValue(json, Map.class);

        // Verify that oldState is a String, not a nested Object/Map
        assertThat(result.get("oldState")).isInstanceOf(String.class);

        String oldStateJson = (String) result.get("oldState");
        assertThat(oldStateJson).contains("\"key\":\"value\"");
        assertThat(oldStateJson).contains("\"number\":123");

        // Verify newState is null
        assertThat(result.get("newState")).isNull();
    }
}
