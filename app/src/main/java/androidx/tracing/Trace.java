package androidx.tracing;

import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class Trace {
    private static Method ColorUtilsCompanion;
    private static Method FlutterError;
    private static long IsEnabledMessage;
    private static Method IsEnabledMessageCompanion;

    public static boolean IsEnabledMessage() {
        if (Build.VERSION.SDK_INT >= 29) {
            return TraceApi29Impl.ColorUtilsCompanion();
        }
        return ColorUtils();
    }

    public static void FlutterError() {
        TraceApi18Impl.IsEnabledMessageCompanion();
    }

    private static boolean ColorUtils() {
        try {
            if (FlutterError == null) {
                IsEnabledMessage = android.os.Trace.class.getField("TRACE_TAG_APP").getLong(null);
                FlutterError = android.os.Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) FlutterError.invoke(null, Long.valueOf(IsEnabledMessage))).booleanValue();
        } catch (Exception e) {
            FlutterError(e);
            return false;
        }
    }

    private static void FlutterError(Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    private Trace() {
    }

    public static void IsEnabledMessageCompanion(String str, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            if (str.length() > 127) {
                str = str.substring(0, 127);
            }
            TraceApi29Impl.FlutterError(str, i);
            return;
        }
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        try {
            if (ColorUtilsCompanion == null) {
                ColorUtilsCompanion = android.os.Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            ColorUtilsCompanion.invoke(null, Long.valueOf(IsEnabledMessage), str, Integer.valueOf(i));
        } catch (Exception e) {
            FlutterError(e);
        }
    }

    public static void ColorUtils(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        TraceApi18Impl.FlutterError(str);
    }

    public static void IsEnabledMessage(String str, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            if (str.length() > 127) {
                str = str.substring(0, 127);
            }
            TraceApi29Impl.ColorUtilsCompanion(str, i);
            return;
        }
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        try {
            if (IsEnabledMessageCompanion == null) {
                IsEnabledMessageCompanion = android.os.Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            IsEnabledMessageCompanion.invoke(null, Long.valueOf(IsEnabledMessage), str, Integer.valueOf(i));
        } catch (Exception e) {
            FlutterError(e);
        }
    }
}
