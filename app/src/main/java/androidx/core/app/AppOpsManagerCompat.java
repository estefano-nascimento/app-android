package androidx.core.app;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class AppOpsManagerCompat {
    private AppOpsManagerCompat() {
    }

    public static String FlutterError(String str) {
        return Api23Impl.FlutterError(str);
    }

    public static int IsEnabledMessageCompanion(Context context, String str, String str2) {
        return Api23Impl.IsEnabledMessage((AppOpsManager) Api23Impl.FlutterError(context, AppOpsManager.class), str, str2);
    }

    public static int ColorUtils(Context context, int i, String str, String str2) {
        if (Build.VERSION.SDK_INT >= 29) {
            AppOpsManager appOpsManagerFlutterError = Api29Impl.FlutterError(context);
            int iIsEnabledMessageCompanion = Api29Impl.IsEnabledMessageCompanion(appOpsManagerFlutterError, str, Binder.getCallingUid(), str2);
            return iIsEnabledMessageCompanion != 0 ? iIsEnabledMessageCompanion : Api29Impl.IsEnabledMessageCompanion(appOpsManagerFlutterError, str, i, Api29Impl.ColorUtils(context));
        }
        return IsEnabledMessageCompanion(context, str, str2);
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static AppOpsManager FlutterError(Context context) {
            return (AppOpsManager) context.getSystemService(AppOpsManager.class);
        }

        static int IsEnabledMessageCompanion(AppOpsManager appOpsManager, String str, int i, String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i, str2);
        }

        static String ColorUtils(Context context) {
            return context.getOpPackageName();
        }
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static String FlutterError(String str) {
            return AppOpsManager.permissionToOp(str);
        }

        static <T> T FlutterError(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }

        static int IsEnabledMessage(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOpNoThrow(str, str2);
        }
    }
}
