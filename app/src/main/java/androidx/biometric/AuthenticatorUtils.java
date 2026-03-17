package androidx.biometric;

import android.os.Build;
import androidx.biometric.BiometricPrompt;

/* JADX INFO: loaded from: classes6.dex */
public class AuthenticatorUtils {
    static boolean ColorUtils(int i) {
        return (i & 32767) != 0;
    }

    public static boolean ColorUtilsCompanion(int i) {
        return (i & 32768) != 0;
    }

    static boolean IsEnabledMessageCompanion(int i) {
        return (i & 255) == 255;
    }

    private AuthenticatorUtils() {
    }

    public static String IsEnabledMessage(int i) {
        return i != 15 ? i != 255 ? i != 32768 ? i != 32783 ? i != 33023 ? String.valueOf(i) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG";
    }

    static int FlutterError(BiometricPrompt.PromptInfo promptInfo, BiometricPrompt.CryptoObject cryptoObject) {
        if (promptInfo.FlutterError != 0) {
            return promptInfo.FlutterError;
        }
        int i = cryptoObject != null ? 15 : 255;
        return promptInfo.IsEnabledMessageCompanion ? 32768 | i : i;
    }

    public static boolean FlutterError(int i) {
        if (i == 15 || i == 255) {
            return true;
        }
        return i != 32768 ? i != 32783 ? i == 33023 || i == 0 : Build.VERSION.SDK_INT < 28 || Build.VERSION.SDK_INT > 29 : Build.VERSION.SDK_INT >= 30;
    }
}
