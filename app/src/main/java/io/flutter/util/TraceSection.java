package io.flutter.util;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes5.dex */
public final class TraceSection implements AutoCloseable {
    public static TraceSection scoped(String str) {
        return new TraceSection(str);
    }

    private TraceSection(String str) {
        begin(str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        end();
    }

    private static String cropSectionName(String str) {
        if (str.length() < 124) {
            return str;
        }
        return str.substring(0, 124) + "...";
    }

    public static void begin(String str) {
        Trace.ColorUtils(cropSectionName(str));
    }

    public static void end() throws RuntimeException {
        Trace.FlutterError();
    }

    public static void beginAsyncSection(String str, int i) {
        Trace.IsEnabledMessageCompanion(cropSectionName(str), i);
    }

    public static void endAsyncSection(String str, int i) {
        Trace.IsEnabledMessage(cropSectionName(str), i);
    }
}
