package com.dynatrace.android.internal.api;

import android.app.Application;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class ProcessAnalyzer {
    private static final String WORKER_PROCESS_NAME = ":dynatrace_replay_service";

    public boolean isInternalProcess() {
        String processNameOrNull = getProcessNameOrNull();
        if (processNameOrNull == null) {
            return false;
        }
        return processNameOrNull.contains(WORKER_PROCESS_NAME);
    }

    String getProcessNameOrNull() {
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (String) Class.forName("android.app.ActivityThread").getMethod("currentProcessName", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception unused) {
                return null;
            }
        }
        return Application.getProcessName();
    }
}
