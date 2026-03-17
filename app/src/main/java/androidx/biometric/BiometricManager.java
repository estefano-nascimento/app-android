package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class BiometricManager {
    private final Injector ColorUtilsCompanion;
    private final FingerprintManagerCompat IsEnabledMessage;
    public final android.hardware.biometrics.BiometricManager IsEnabledMessageCompanion;

    public interface Authenticators {
    }

    interface Injector {
        FingerprintManagerCompat ColorUtils();

        boolean FlutterError();

        boolean IsEnabledMessage();

        boolean IsEnabledMessageCompanion();

        boolean ToggleMessage();

        android.hardware.biometrics.BiometricManager cw_();
    }

    public static class Strings {
    }

    class StringsCompat {
    }

    static class DefaultInjector implements Injector {
        private final Context ColorUtilsCompanion;

        DefaultInjector(Context context) {
            this.ColorUtilsCompanion = context.getApplicationContext();
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public final android.hardware.biometrics.BiometricManager cw_() {
            return Api29Impl.ct_(this.ColorUtilsCompanion);
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public final FingerprintManagerCompat ColorUtils() {
            return FingerprintManagerCompat.ColorUtils(this.ColorUtilsCompanion);
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public final boolean IsEnabledMessageCompanion() {
            return KeyguardUtils.IsEnabledMessageCompanion(this.ColorUtilsCompanion) != null;
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public final boolean FlutterError() {
            return KeyguardUtils.ColorUtilsCompanion(this.ColorUtilsCompanion);
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public final boolean IsEnabledMessage() {
            return PackageUtils.IsEnabledMessage(this.ColorUtilsCompanion);
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public final boolean ToggleMessage() {
            return DeviceUtils.ColorUtilsCompanion(this.ColorUtilsCompanion, Build.MODEL);
        }
    }

    public static BiometricManager ColorUtils(Context context) {
        return new BiometricManager(new DefaultInjector(context));
    }

    private BiometricManager(Injector injector) {
        this.ColorUtilsCompanion = injector;
        this.IsEnabledMessageCompanion = Build.VERSION.SDK_INT >= 29 ? injector.cw_() : null;
        this.IsEnabledMessage = Build.VERSION.SDK_INT <= 29 ? injector.ColorUtils() : null;
    }

    public final int ColorUtilsCompanion(int i) {
        if (!AuthenticatorUtils.FlutterError(i)) {
            return -2;
        }
        if (i == 0 || !this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
            return 12;
        }
        if (AuthenticatorUtils.ColorUtilsCompanion(i)) {
            return this.ColorUtilsCompanion.FlutterError() ? 0 : 11;
        }
        if (Build.VERSION.SDK_INT != 29) {
            if (Build.VERSION.SDK_INT == 28) {
                if (this.ColorUtilsCompanion.IsEnabledMessage()) {
                    return IsEnabledMessageCompanion();
                }
                return 12;
            }
            return FlutterError();
        }
        if (AuthenticatorUtils.IsEnabledMessageCompanion(i)) {
            android.hardware.biometrics.BiometricManager biometricManager = this.IsEnabledMessageCompanion;
            if (biometricManager == null) {
                return 1;
            }
            return Api29Impl.cs_(biometricManager);
        }
        return ColorUtilsCompanion();
    }

    private int ColorUtilsCompanion() {
        BiometricPrompt.CryptoObject cryptoObjectCy_;
        Method methodIsEnabledMessage = Api29Impl.IsEnabledMessage();
        if (methodIsEnabledMessage != null && (cryptoObjectCy_ = CryptoObjectUtils.cy_(CryptoObjectUtils.IsEnabledMessage())) != null) {
            try {
                Object objInvoke = Build.VERSION.SDK_INT == 29 ? methodIsEnabledMessage.invoke(this.IsEnabledMessageCompanion, cryptoObjectCy_) : null;
                if (objInvoke instanceof Integer) {
                    return ((Integer) objInvoke).intValue();
                }
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
        android.hardware.biometrics.BiometricManager biometricManager = this.IsEnabledMessageCompanion;
        int iCs_ = biometricManager != null ? Api29Impl.cs_(biometricManager) : 1;
        return (this.ColorUtilsCompanion.ToggleMessage() || iCs_ != 0) ? iCs_ : IsEnabledMessageCompanion();
    }

    private int IsEnabledMessageCompanion() {
        if (this.ColorUtilsCompanion.FlutterError()) {
            return FlutterError() == 0 ? 0 : -1;
        }
        return FlutterError();
    }

    private int FlutterError() {
        FingerprintManagerCompat fingerprintManagerCompat = this.IsEnabledMessage;
        if (fingerprintManagerCompat == null) {
            return 1;
        }
        if (fingerprintManagerCompat.FlutterError()) {
            return !this.IsEnabledMessage.ColorUtilsCompanion() ? 11 : 0;
        }
        return 12;
    }

    static class Api31Impl {
        private Api31Impl() {
        }
    }

    public static class Api30Impl {
        private Api30Impl() {
        }

        public static int cu_(android.hardware.biometrics.BiometricManager biometricManager, int i) {
            return biometricManager.canAuthenticate(i);
        }
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static android.hardware.biometrics.BiometricManager ct_(Context context) {
            return (android.hardware.biometrics.BiometricManager) context.getSystemService(android.hardware.biometrics.BiometricManager.class);
        }

        static int cs_(android.hardware.biometrics.BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }

        static Method IsEnabledMessage() {
            try {
                return android.hardware.biometrics.BiometricManager.class.getMethod("canAuthenticate", BiometricPrompt.CryptoObject.class);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }
}
