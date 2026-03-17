package com.dynatrace.android.agent.metrics;

/* JADX INFO: loaded from: classes.dex */
public class AppVersion {
    private final long versionCode;
    private final String versionName;

    public long getVersionCode() {
        return this.versionCode;
    }

    public String getVersionName() {
        return this.versionName;
    }

    private AppVersion(long j, String str) {
        this.versionCode = j;
        this.versionName = str;
    }

    public static AppVersion createAppVersion(long j, String str) {
        if (j < 1) {
            return null;
        }
        return new AppVersion(j, str);
    }
}
