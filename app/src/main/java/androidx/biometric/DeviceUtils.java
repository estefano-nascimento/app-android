package androidx.biometric;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes6.dex */
class DeviceUtils {
    private DeviceUtils() {
    }

    static boolean FlutterError(Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        return ColorUtils(context, str, R.array.IsEnabledMessage) || FlutterError(context, str2, R.array.ColorUtils);
    }

    static boolean ColorUtils(Context context, String str) {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        return FlutterError(context, str, R.array.IsEnabledMessageCompanion);
    }

    static boolean IsEnabledMessageCompanion(Context context, String str) {
        if (Build.VERSION.SDK_INT != 29) {
            return false;
        }
        return ColorUtilsCompanion(context, str, R.array.FlutterError);
    }

    static boolean ColorUtilsCompanion(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            return false;
        }
        return ColorUtilsCompanion(context, str, R.array.ColorUtilsCompanion);
    }

    static boolean FlutterError(Context context, String str) {
        if (Build.VERSION.SDK_INT != 29) {
            return false;
        }
        return !ColorUtils(context, str, R.array.WakelockPlusApi);
    }

    private static boolean ColorUtils(Context context, String str, int i) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i)) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean FlutterError(Context context, String str, int i) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i)) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean ColorUtilsCompanion(Context context, String str, int i) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i)) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
