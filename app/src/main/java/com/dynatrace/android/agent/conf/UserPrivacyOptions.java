package com.dynatrace.android.agent.conf;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class UserPrivacyOptions {
    private static final String LOGTAG = Global.LOG_PREFIX + "UserPrivacyOptions";
    private final boolean crashReplayOptedIn;
    private final boolean crashReportingOptedIn;
    private final DataCollectionLevel dataCollectionLevel;
    private final Boolean screenRecordOptedIn;

    public final DataCollectionLevel getDataCollectionLevel() {
        return this.dataCollectionLevel;
    }

    public final boolean isCrashReplayOptedIn() {
        return this.crashReplayOptedIn;
    }

    public final boolean isCrashReportingOptedIn() {
        return this.crashReportingOptedIn;
    }

    public final Boolean isScreenRecordOptedIn() {
        return this.screenRecordOptedIn;
    }

    private UserPrivacyOptions(Builder builder) {
        this.dataCollectionLevel = builder.dataCollectionLevel;
        this.crashReportingOptedIn = builder.crashReportingOptedIn;
        this.crashReplayOptedIn = builder.crashReplayOptedIn;
        this.screenRecordOptedIn = builder.screenRecordOptedIn;
    }

    public static Builder builder() {
        return new Builder();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UserPrivacyOptions userPrivacyOptions = (UserPrivacyOptions) obj;
        return this.dataCollectionLevel == userPrivacyOptions.dataCollectionLevel && this.crashReportingOptedIn == userPrivacyOptions.crashReportingOptedIn && this.crashReplayOptedIn == userPrivacyOptions.crashReplayOptedIn && Objects.equals(this.screenRecordOptedIn, userPrivacyOptions.screenRecordOptedIn);
    }

    public final int hashCode() {
        int iHashCode = this.dataCollectionLevel.hashCode();
        boolean z = this.crashReportingOptedIn;
        boolean z2 = this.crashReplayOptedIn;
        Boolean bool = this.screenRecordOptedIn;
        return (((((iHashCode * 31) + (z ? 1 : 0)) * 31) + (z2 ? 1 : 0)) * 31) + ((bool == null || !bool.booleanValue()) ? 0 : 1);
    }

    public final String toString() {
        return "UserPrivacyOptions{dataCollectionLevel=" + this.dataCollectionLevel + ", crashReportingOptedIn=" + this.crashReportingOptedIn + ", crashReplayOptedIn=" + this.crashReplayOptedIn + ", screenRecordOptedIn=" + this.screenRecordOptedIn + '}';
    }

    public final Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {
        private boolean crashReplayOptedIn;
        private boolean crashReportingOptedIn;
        private DataCollectionLevel dataCollectionLevel;
        private Boolean screenRecordOptedIn;

        public Builder withCrashReplayOptedIn(boolean z) {
            if (this.screenRecordOptedIn == null) {
                this.crashReplayOptedIn = z;
            }
            return this;
        }

        public Builder withCrashReportingOptedIn(boolean z) {
            this.crashReportingOptedIn = z;
            return this;
        }

        public Builder() {
            this.dataCollectionLevel = DataCollectionLevel.OFF;
            this.crashReportingOptedIn = false;
            this.crashReplayOptedIn = false;
            this.screenRecordOptedIn = null;
        }

        private Builder(UserPrivacyOptions userPrivacyOptions) {
            this.dataCollectionLevel = userPrivacyOptions.dataCollectionLevel;
            this.crashReportingOptedIn = userPrivacyOptions.crashReportingOptedIn;
            this.crashReplayOptedIn = userPrivacyOptions.crashReplayOptedIn;
            this.screenRecordOptedIn = userPrivacyOptions.screenRecordOptedIn;
        }

        public Builder withDataCollectionLevel(DataCollectionLevel dataCollectionLevel) {
            if (dataCollectionLevel != null) {
                this.dataCollectionLevel = dataCollectionLevel;
                return this;
            }
            if (Global.DEBUG) {
                Utility.zlogE(UserPrivacyOptions.LOGTAG, "dataCollectionLevel == null is not allowed");
            }
            return this;
        }

        public Builder withScreenRecordOptedIn(Boolean bool) {
            this.screenRecordOptedIn = bool;
            if (bool != null) {
                this.crashReplayOptedIn = bool.booleanValue();
            }
            return this;
        }

        public UserPrivacyOptions build() {
            return new UserPrivacyOptions(this);
        }
    }
}
