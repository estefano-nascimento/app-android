package com.tencent.could.aicamare.util;

import com.tencent.could.aicamare.callback.CameraLoggerCallBack;

/* JADX INFO: loaded from: classes10.dex */
public class CameraLogger {
    public static LOG_LEVEL a = LOG_LEVEL.LEVEL_VERBOSE;

    public enum LOG_LEVEL {
        LEVEL_VERBOSE,
        LEVEL_DEBUG,
        LEVEL_INFO,
        LEVEL_WARN,
        LEVEL_ERROR,
        LEVEL_NONE
    }

    public static void a(String str, String str2, CameraLoggerCallBack cameraLoggerCallBack) {
        if (LOG_LEVEL.LEVEL_DEBUG.compareTo(a) >= 0) {
            a(true, str, str2, cameraLoggerCallBack);
        }
    }

    public static void b(String str, String str2, CameraLoggerCallBack cameraLoggerCallBack) {
        if (LOG_LEVEL.LEVEL_ERROR.compareTo(a) >= 0) {
            a(false, str, str2, cameraLoggerCallBack);
        }
    }

    public static void a(boolean z, String str, String str2, CameraLoggerCallBack cameraLoggerCallBack) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("[ai-camera-debug]");
        } else {
            sb.append("[ai-camera-error]");
        }
        sb.append(str2);
        if (cameraLoggerCallBack != null) {
            cameraLoggerCallBack.logger(str, sb.toString());
        }
    }
}
