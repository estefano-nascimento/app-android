package com.microsoft.appcenter.utils;

import android.os.Process;

/* JADX INFO: loaded from: classes10.dex */
public class ShutdownHelper {
    ShutdownHelper() {
    }

    public static void IsEnabledMessageCompanion() {
        Process.killProcess(Process.myPid());
        System.exit(10);
    }
}
