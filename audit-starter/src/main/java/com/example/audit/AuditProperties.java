package com.example.audit;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.audit")
public class AuditProperties {
    /**
     * Name of the Pub/Sub topic to publish audit events to.
     */
    private String topicName = "audit-events";

    /**
     * Whether auditing is enabled.
     */
    private boolean enabled = true;

    public String getTopicName() {
        return topicName;
    }

    public void setTopicName(String topicName) {
        this.topicName = topicName;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
