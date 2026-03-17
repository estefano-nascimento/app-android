package com.google.android.datatransport.runtime.logging;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes9.dex */
public final class Logging {
    private static final String LOG_PREFIX = "TRuntime.";
    private static final int MAX_LOG_TAG_SIZE_IN_SDK_N = 23;

    private Logging() {
    }

    private static String getTag(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return concatTag(LOG_PREFIX, str);
        }
        StringBuilder sb = new StringBuilder(LOG_PREFIX);
        sb.append(str);
        return sb.toString();
    }

    private static String concatTag(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        String string = sb.toString();
        return string.length() > 23 ? string.substring(0, 23) : string;
    }

    public static void d(String str, String str2) {
        getTag(str);
    }

    public static void d(String str, String str2, Object obj) {
        Log.isLoggable(getTag(str), 3);
    }

    public static void d(String str, String str2, Object obj, Object obj2) {
        Log.isLoggable(getTag(str), 3);
    }

    public static void d(String str, String str2, Object... objArr) {
        getTag(str);
    }

    public static void i(String str, String str2, Object obj) {
        Log.isLoggable(getTag(str), 4);
    }

    public static void e(String str, String str2, Throwable th) {
        getTag(str);
    }

    public static void w(String str, String str2, Object obj) {
        Log.isLoggable(getTag(str), 5);
    }
}
