package com.airbnb.lottie.utils;

import com.airbnb.lottie.LottieLogger;

/* JADX INFO: loaded from: classes4.dex */
public class Logger {
    private static LottieLogger FlutterError = new LogcatLogger();

    public static void ColorUtils(String str) {
        FlutterError.IsEnabledMessageCompanion(str);
    }

    public static void IsEnabledMessageCompanion(String str) {
        FlutterError.ColorUtils(str);
    }

    public static void FlutterError(String str, Throwable th) {
        FlutterError.ColorUtilsCompanion(str);
    }
}
