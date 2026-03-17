package com.dynatrace.android.agent.data;

/* JADX INFO: loaded from: classes.dex */
enum SessionState {
    CREATED(true, false),
    ENABLED(true, true),
    DISABLED(false, true);

    private boolean active;
    private boolean configurationApplied;

    final boolean isActive() {
        return this.active;
    }

    final boolean isConfigurationApplied() {
        return this.configurationApplied;
    }

    SessionState(boolean z, boolean z2) {
        this.active = z;
        this.configurationApplied = z2;
    }
}
