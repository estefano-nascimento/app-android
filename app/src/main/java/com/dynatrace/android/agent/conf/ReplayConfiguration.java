package com.dynatrace.android.agent.conf;

/* JADX INFO: loaded from: classes.dex */
public final class ReplayConfiguration {
    public static final int DEFAULT_PROTOCOL_VERSION = 1;
    public static final boolean DEFAULT_REPLAY_CAPTURE = false;
    public static final ReplayConfiguration DEFAULT_REPLAY_CONFIGURATION = builder().build();
    public static final boolean DEFAULT_REPLAY_CRASHES_ENABLED = false;
    public static final boolean DEFAULT_REPLAY_FULL_SESSION_CONFIG_RECEIVED = false;
    public static final boolean DEFAULT_REPLAY_PIXEL_COPY_ENABLED = false;
    public static final int DEFAULT_REPLAY_SELFMONITORING = 0;
    public static final int DEFAULT_REPLAY_TRAFFIC_CONTROL_PERCENTAGE = 0;
    public static final int DEFAULT_RETENTION_TIME = 0;
    private final boolean capture;
    private final boolean crashesEnabled;
    private final boolean fullSessionConfigReceived;
    private final boolean pixelCopyEnabled;
    private final int protocolVersion;
    private final int retentionTimeInMinutes;
    private final int selfMonitoring;
    private final int trafficControlPercentage;

    public final boolean getCrashesEnabled() {
        return this.crashesEnabled;
    }

    public final boolean getFullSessionConfigReceived() {
        return this.fullSessionConfigReceived;
    }

    public final int getProtocolVersion() {
        return this.protocolVersion;
    }

    public final int getRetentionTimeInMinutes() {
        return this.retentionTimeInMinutes;
    }

    public final int getSelfMonitoring() {
        return this.selfMonitoring;
    }

    public final int getTrafficControlPercentage() {
        return this.trafficControlPercentage;
    }

    public final int hashCode() {
        boolean z = this.capture;
        boolean z2 = this.fullSessionConfigReceived;
        boolean z3 = this.crashesEnabled;
        int i = this.trafficControlPercentage;
        int i2 = this.retentionTimeInMinutes;
        return ((((((((((((((z ? 1 : 0) * 31) + (z2 ? 1 : 0)) * 31) + (z3 ? 1 : 0)) * 31) + i) * 31) + ((i2 >>> 32) ^ i2)) * 31) + this.protocolVersion) * 31) + this.selfMonitoring) * 31) + (this.pixelCopyEnabled ? 1 : 0);
    }

    public final boolean isCaptureOn() {
        return this.capture;
    }

    public final boolean isPixelCopyEnabled() {
        return this.pixelCopyEnabled;
    }

    private ReplayConfiguration(Builder builder) {
        this.capture = builder.capture;
        this.fullSessionConfigReceived = builder.fullSessionConfigReceived;
        this.crashesEnabled = builder.crashesEnabled;
        this.trafficControlPercentage = builder.trafficControlPercentage;
        this.retentionTimeInMinutes = builder.retentionTimeInMinutes;
        this.protocolVersion = builder.protocolVersion;
        this.selfMonitoring = builder.selfMonitoring;
        this.pixelCopyEnabled = builder.pixelCopyEnabled;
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
        ReplayConfiguration replayConfiguration = (ReplayConfiguration) obj;
        return this.capture == replayConfiguration.capture && this.fullSessionConfigReceived == replayConfiguration.fullSessionConfigReceived && this.retentionTimeInMinutes == replayConfiguration.retentionTimeInMinutes && this.crashesEnabled == replayConfiguration.crashesEnabled && this.protocolVersion == replayConfiguration.protocolVersion && this.selfMonitoring == replayConfiguration.selfMonitoring && this.trafficControlPercentage == replayConfiguration.trafficControlPercentage && this.pixelCopyEnabled == replayConfiguration.pixelCopyEnabled;
    }

    public final String toString() {
        return "ReplayConfiguration{capture=" + this.capture + ", fullSessionConfigReceived=" + this.fullSessionConfigReceived + ", crashesEnabled=" + this.crashesEnabled + ", trafficControlPercentage=" + this.trafficControlPercentage + ", retentionTime=" + this.retentionTimeInMinutes + ", protocolVersion=" + this.protocolVersion + ", selfMonitoring=" + this.selfMonitoring + ", pixelCopy=" + this.pixelCopyEnabled + '}';
    }

    public static class Builder {
        private boolean capture;
        private boolean crashesEnabled;
        private boolean fullSessionConfigReceived;
        private boolean pixelCopyEnabled;
        private int protocolVersion;
        private int retentionTimeInMinutes;
        private int selfMonitoring;
        private int trafficControlPercentage;

        public Builder withCapture(boolean z) {
            this.capture = z;
            return this;
        }

        public Builder withCrashesEnabled(boolean z) {
            this.crashesEnabled = z;
            return this;
        }

        public Builder withFullSessionConfigReceived(boolean z) {
            this.fullSessionConfigReceived = z;
            return this;
        }

        public Builder withPixelCopyEnabled(boolean z) {
            this.pixelCopyEnabled = z;
            return this;
        }

        public Builder withProtocolVersion(int i) {
            this.protocolVersion = i;
            return this;
        }

        public Builder withRetentionTimeInMinutes(int i) {
            this.retentionTimeInMinutes = i;
            return this;
        }

        public Builder withSelfMonitoring(int i) {
            this.selfMonitoring = i;
            return this;
        }

        public Builder withTrafficControlPercentage(int i) {
            this.trafficControlPercentage = i;
            return this;
        }

        public Builder() {
            this.capture = false;
            this.fullSessionConfigReceived = false;
            this.crashesEnabled = false;
            this.trafficControlPercentage = 0;
            this.retentionTimeInMinutes = 0;
            this.protocolVersion = 1;
            this.selfMonitoring = 0;
            this.pixelCopyEnabled = false;
        }

        public Builder(ReplayConfiguration replayConfiguration) {
            this.capture = replayConfiguration.capture;
            this.fullSessionConfigReceived = replayConfiguration.fullSessionConfigReceived;
            this.crashesEnabled = replayConfiguration.crashesEnabled;
            this.trafficControlPercentage = replayConfiguration.trafficControlPercentage;
            this.retentionTimeInMinutes = replayConfiguration.retentionTimeInMinutes;
            this.protocolVersion = replayConfiguration.protocolVersion;
            this.selfMonitoring = replayConfiguration.selfMonitoring;
            this.pixelCopyEnabled = replayConfiguration.pixelCopyEnabled;
        }

        public ReplayConfiguration build() {
            return new ReplayConfiguration(this);
        }
    }
}
