package androidx.biometric;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes6.dex */
class PackageUtils {
    private PackageUtils() {
    }

    static boolean IsEnabledMessage(Context context) {
        return (context == null || context.getPackageManager() == null || !Api23Impl.ColorUtilsCompanion(context.getPackageManager())) ? false : true;
    }

    static boolean ColorUtilsCompanion(Context context) {
        return Build.VERSION.SDK_INT >= 29 && context != null && context.getPackageManager() != null && Api29Impl.IsEnabledMessage(context.getPackageManager());
    }

    static boolean IsEnabledMessageCompanion(Context context) {
        return Build.VERSION.SDK_INT >= 29 && context != null && context.getPackageManager() != null && Api29Impl.IsEnabledMessageCompanion(context.getPackageManager());
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static boolean ColorUtilsCompanion(PackageManager packageManager) {
            return packageManager.hasSystemFeature("android.hardware.fingerprint");
        }
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static boolean IsEnabledMessage(PackageManager packageManager) {
            return packageManager.hasSystemFeature("android.hardware.biometrics.face");
        }

        static boolean IsEnabledMessageCompanion(PackageManager packageManager) {
            return packageManager.hasSystemFeature("android.hardware.biometrics.iris");
        }
    }
}
