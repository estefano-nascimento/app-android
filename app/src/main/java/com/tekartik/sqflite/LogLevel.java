package com.tekartik.sqflite;

import io.flutter.plugin.common.MethodCall;

/* JADX INFO: loaded from: classes10.dex */
public class LogLevel {
    static boolean ColorUtilsCompanion(int i) {
        return i >= 2;
    }

    static boolean IsEnabledMessageCompanion(int i) {
        return i > 0;
    }

    static Integer IsEnabledMessageCompanion(MethodCall methodCall) {
        return (Integer) methodCall.argument("logLevel");
    }
}
