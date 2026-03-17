package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class TraceCompat {
    private static Method ColorUtils;
    private static Method ColorUtilsCompanion;
    private static long FlutterError;
    private static Method IsEnabledMessage;
    private static Method IsEnabledMessageCompanion;

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                FlutterError = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                ColorUtilsCompanion = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                IsEnabledMessageCompanion = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                ColorUtils = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                IsEnabledMessage = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            } catch (Exception unused) {
            }
        }
    }

    public static void IsEnabledMessage(String str) {
        Trace.beginSection(str);
    }

    public static void FlutterError() {
        Trace.endSection();
    }

    private TraceCompat() {
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api29Impl {
        private Api29Impl() {
        }
    }
}
