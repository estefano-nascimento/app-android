package com.tencent.cloud.ai.network.helper;

/* JADX INFO: loaded from: classes10.dex */
public class NetworkLogger {
    public static LOG_LEVEL FlutterError = LOG_LEVEL.LEVEL_INFO;

    public enum LOG_LEVEL {
        LEVEL_VERBOSE,
        LEVEL_DEBUG,
        LEVEL_INFO,
        LEVEL_WARN,
        LEVEL_ERROR,
        LEVEL_NONE
    }

    public static void ColorUtils(String str, String str2, NetworkLoggerCallBack networkLoggerCallBack) {
        if (LOG_LEVEL.LEVEL_DEBUG.compareTo(FlutterError) >= 0) {
            FlutterError(str, str2, networkLoggerCallBack);
        }
    }

    private static void FlutterError(String str, String str2, NetworkLoggerCallBack networkLoggerCallBack) {
        StringBuilder sb = new StringBuilder();
        sb.append("[ai-network-debug]");
        sb.append(str2);
        if (networkLoggerCallBack != null) {
            networkLoggerCallBack.logger(str, sb.toString());
        }
    }

    public static void IsEnabledMessageCompanion(String str, String str2, NetworkLoggerCallBack networkLoggerCallBack) {
        if (LOG_LEVEL.LEVEL_INFO.compareTo(FlutterError) >= 0) {
            FlutterError(str, str2, networkLoggerCallBack);
        }
    }

    public static void IsEnabledMessageCompanion(LOG_LEVEL log_level) {
        FlutterError = log_level;
    }
}
