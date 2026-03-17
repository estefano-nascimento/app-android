package androidx.media3.common.util;

import android.text.TextUtils;
import com.dynatrace.android.agent.Global;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes6.dex */
public final class Log {
    private static boolean ColorUtilsCompanion = true;
    private static int IsEnabledMessage;
    private static final Object IsEnabledMessageCompanion = new Object();
    private static Logger ColorUtils = Logger.IsEnabledMessage;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface LogLevel {
    }

    public interface Logger {
        public static final Logger IsEnabledMessage = new Logger() { // from class: androidx.media3.common.util.Log.Logger.1
            @Override // androidx.media3.common.util.Log.Logger
            public final void FlutterError(String str) {
                Log.FlutterError(str, (Throwable) null);
            }

            @Override // androidx.media3.common.util.Log.Logger
            public final void ColorUtils(String str) {
                Log.FlutterError(str, (Throwable) null);
            }

            @Override // androidx.media3.common.util.Log.Logger
            public final void ColorUtils(String str, Throwable th) {
                Log.FlutterError(str, th);
            }

            @Override // androidx.media3.common.util.Log.Logger
            public final void IsEnabledMessageCompanion(String str, Throwable th) {
                Log.FlutterError(str, th);
            }
        };

        void ColorUtils(String str);

        void ColorUtils(String str, Throwable th);

        void FlutterError(String str);

        void IsEnabledMessageCompanion(String str, Throwable th);
    }

    private Log() {
    }

    @Pure
    public static void IsEnabledMessage(String str, String str2) {
        synchronized (IsEnabledMessageCompanion) {
            if (IsEnabledMessage == 0) {
                ColorUtils.FlutterError(str2);
            }
        }
    }

    @Pure
    public static void IsEnabledMessageCompanion(String str, String str2) {
        synchronized (IsEnabledMessageCompanion) {
            if (IsEnabledMessage <= 1) {
                ColorUtils.ColorUtils(str2);
            }
        }
    }

    @Pure
    public static void ColorUtils(String str, String str2) {
        synchronized (IsEnabledMessageCompanion) {
            if (IsEnabledMessage <= 2) {
                ColorUtils.ColorUtils(str2, null);
            }
        }
    }

    @Pure
    public static void IsEnabledMessage(String str, String str2, Throwable th) {
        synchronized (IsEnabledMessageCompanion) {
            if (IsEnabledMessage <= 2) {
                ColorUtils.ColorUtils(str2, th);
            }
        }
    }

    @Pure
    public static void FlutterError(String str, String str2) {
        synchronized (IsEnabledMessageCompanion) {
            if (IsEnabledMessage <= 3) {
                ColorUtils.IsEnabledMessageCompanion(str2, null);
            }
        }
    }

    @Pure
    public static void ColorUtilsCompanion(String str, String str2, Throwable th) {
        synchronized (IsEnabledMessageCompanion) {
            if (IsEnabledMessage <= 3) {
                ColorUtils.IsEnabledMessageCompanion(str2, th);
            }
        }
    }

    @Pure
    public static String ColorUtils(Throwable th) {
        if (th == null) {
            return null;
        }
        synchronized (IsEnabledMessageCompanion) {
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                try {
                    if (cause instanceof UnknownHostException) {
                        return "UnknownHostException (no network)";
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!ColorUtilsCompanion) {
                return th.getMessage();
            }
            return android.util.Log.getStackTraceString(th).trim().replace("\t", "    ");
        }
    }

    @Pure
    public static String FlutterError(String str, Throwable th) {
        String strColorUtils = ColorUtils(th);
        if (TextUtils.isEmpty(strColorUtils)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("\n  ");
        sb.append(strColorUtils.replace(Global.NEWLINE, "\n  "));
        sb.append('\n');
        return sb.toString();
    }
}
