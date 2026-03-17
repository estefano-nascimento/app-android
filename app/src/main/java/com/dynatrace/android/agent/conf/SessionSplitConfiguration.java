package com.dynatrace.android.agent.conf;

/* JADX INFO: loaded from: classes.dex */
public final class SessionSplitConfiguration {
    public static final int DEFAULT_MAX_SESSION_DURATION_MINS = 360;
    static final SessionSplitConfiguration DEFAULT_SESSION_SPLIT_CONFIGURATION = builder().build();
    public static final int DEFAULT_SESSION_TIMEOUT_SEC = 600;
    private final int inactivityTimeout;
    private final int maxSessionDuration;

    public final long getInactivityTimeoutMs() {
        return ((long) this.inactivityTimeout) * 1000;
    }

    public final long getInactivityTimeoutSeconds() {
        return this.inactivityTimeout;
    }

    public final long getMaxSessionDurationMinutes() {
        return this.maxSessionDuration;
    }

    public final long getMaxSessionDurationMs() {
        return ((long) (this.maxSessionDuration * 60)) * 1000;
    }

    public final int hashCode() {
        return (this.maxSessionDuration * 31) + this.inactivityTimeout;
    }

    private SessionSplitConfiguration(Builder builder) {
        this.maxSessionDuration = builder.maxSessionDuration;
        this.inactivityTimeout = builder.inactivityTimeout;
    }

    public static Builder builder() {
        return new Builder();
    }

    public final Builder newBuilder() {
        return new Builder(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SessionSplitConfiguration sessionSplitConfiguration = (SessionSplitConfiguration) obj;
        return this.maxSessionDuration == sessionSplitConfiguration.maxSessionDuration && this.inactivityTimeout == sessionSplitConfiguration.inactivityTimeout;
    }

    public final String toString() {
        return "SessionSplitConfiguration{maxSessionDuration=" + this.maxSessionDuration + ", inactivityTimeout=" + this.inactivityTimeout + '}';
    }

    public static class Builder {
        private int inactivityTimeout;
        private int maxSessionDuration;

        public Builder withInactivityTimeout(int i) {
            this.inactivityTimeout = i;
            return this;
        }

        public Builder withMaxSessionDuration(int i) {
            this.maxSessionDuration = i;
            return this;
        }

        public Builder() {
            this.maxSessionDuration = SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
            this.inactivityTimeout = 600;
        }

        public Builder(SessionSplitConfiguration sessionSplitConfiguration) {
            this.maxSessionDuration = sessionSplitConfiguration.maxSessionDuration;
            this.inactivityTimeout = sessionSplitConfiguration.inactivityTimeout;
        }

        public SessionSplitConfiguration build() {
            return new SessionSplitConfiguration(this);
        }
    }
}
