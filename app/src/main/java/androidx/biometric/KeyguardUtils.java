package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
class KeyguardUtils {
    private KeyguardUtils() {
    }

    static KeyguardManager IsEnabledMessageCompanion(Context context) {
        return Api23Impl.ColorUtilsCompanion(context);
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static KeyguardManager ColorUtilsCompanion(Context context) {
            return (KeyguardManager) context.getSystemService(KeyguardManager.class);
        }

        static boolean FlutterError(KeyguardManager keyguardManager) {
            return keyguardManager.isDeviceSecure();
        }
    }

    static class Api16Impl {
        private Api16Impl() {
        }
    }

    static boolean ColorUtilsCompanion(Context context) {
        KeyguardManager keyguardManagerColorUtilsCompanion = Api23Impl.ColorUtilsCompanion(context);
        if (keyguardManagerColorUtilsCompanion == null) {
            return false;
        }
        return Api23Impl.FlutterError(keyguardManagerColorUtilsCompanion);
    }
}
