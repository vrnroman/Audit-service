package com.example.audit;

import com.example.audit.model.AuditEvent;
import com.example.audit.model.AuditPayload;
import com.google.cloud.spring.pubsub.core.PubSubTemplate;
import org.slf4j.MDC;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.Instant;
import java.util.UUID;

public class AuditPublisher {

    private final PubSubTemplate pubSubTemplate;
    private final AuditProperties properties;
    private final String serviceName;

    public AuditPublisher(PubSubTemplate pubSubTemplate, AuditProperties properties, String serviceName) {
        this.pubSubTemplate = pubSubTemplate;
        this.properties = properties;
        this.serviceName = serviceName;
    }

    public void log(String action, String resourceType, String resourceId, AuditPayload payload) {
        if (!properties.isEnabled()) {
            return;
        }

        String principal = getPrincipal();
        String traceId = getTraceId();

        AuditEvent event = new AuditEvent(
            UUID.randomUUID(),
            Instant.now(),
            traceId,
            principal,
            serviceName,
            action,
            resourceType,
            resourceId,
            payload
        );

        pubSubTemplate.publish(properties.getTopicName(), event);
    }

    private String getPrincipal() {
        try {
            // Check if class exists to avoid NoClassDefFoundError if security is not on classpath at runtime
            // although 'provided' dependency is used during compile.
            // A better way in a starter is using a separate collaborator, but for simplicity:
            if (hasSecurityContext()) {
               return extractPrincipalFromSecurityContext();
            }
        } catch (Throwable t) {
            // Ignore security errors
        }
        return "anonymous";
    }

    // Helper method to isolate class loading
    private boolean hasSecurityContext() {
        try {
            Class.forName("org.springframework.security.core.context.SecurityContextHolder");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    private String extractPrincipalFromSecurityContext() {
        SecurityContext context = SecurityContextHolder.getContext();
        Authentication authentication = context.getAuthentication();
        if (authentication != null) {
            return authentication.getName();
        }
        return "anonymous";
    }

    private String getTraceId() {
        String traceId = MDC.get("traceId");
        if (traceId == null) {
            traceId = MDC.get("X-B3-TraceId");
        }
        if (traceId == null) {
            traceId = UUID.randomUUID().toString();
        }
        return traceId;
    }
}
