package androidx.core.hardware.fingerprint;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Handler;
import androidx.core.os.CancellationSignal;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class FingerprintManagerCompat {
    private final Context ColorUtilsCompanion;

    public static abstract class AuthenticationCallback {
        public void ColorUtilsCompanion(int i, CharSequence charSequence) {
        }

        public void FlutterError(int i, CharSequence charSequence) {
        }

        public void IsEnabledMessageCompanion() {
        }

        public void IsEnabledMessageCompanion(AuthenticationResult authenticationResult) {
        }
    }

    public static FingerprintManagerCompat ColorUtils(Context context) {
        return new FingerprintManagerCompat(context);
    }

    private FingerprintManagerCompat(Context context) {
        this.ColorUtilsCompanion = context;
    }

    public boolean ColorUtilsCompanion() {
        FingerprintManager fingerprintManagerIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion);
        return fingerprintManagerIsEnabledMessage != null && Api23Impl.FlutterError(fingerprintManagerIsEnabledMessage);
    }

    public boolean FlutterError() {
        FingerprintManager fingerprintManagerIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion);
        return fingerprintManagerIsEnabledMessage != null && Api23Impl.ColorUtilsCompanion(fingerprintManagerIsEnabledMessage);
    }

    @Deprecated
    public void ColorUtilsCompanion(CryptoObject cryptoObject, int i, CancellationSignal cancellationSignal, AuthenticationCallback authenticationCallback, Handler handler) {
        FlutterError(cryptoObject, i, cancellationSignal != null ? (android.os.CancellationSignal) cancellationSignal.IsEnabledMessage() : null, authenticationCallback, handler);
    }

    public void FlutterError(CryptoObject cryptoObject, int i, android.os.CancellationSignal cancellationSignal, AuthenticationCallback authenticationCallback, Handler handler) {
        FingerprintManager fingerprintManagerIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion);
        if (fingerprintManagerIsEnabledMessage != null) {
            Api23Impl.IsEnabledMessageCompanion(fingerprintManagerIsEnabledMessage, FlutterError(cryptoObject), cancellationSignal, i, ColorUtilsCompanion(authenticationCallback), handler);
        }
    }

    private static FingerprintManager IsEnabledMessage(Context context) {
        return Api23Impl.IsEnabledMessage(context);
    }

    private static FingerprintManager.CryptoObject FlutterError(CryptoObject cryptoObject) {
        return Api23Impl.IsEnabledMessageCompanion(cryptoObject);
    }

    static CryptoObject FlutterError(FingerprintManager.CryptoObject cryptoObject) {
        return Api23Impl.ColorUtils(cryptoObject);
    }

    private static FingerprintManager.AuthenticationCallback ColorUtilsCompanion(final AuthenticationCallback authenticationCallback) {
        return new FingerprintManager.AuthenticationCallback() { // from class: androidx.core.hardware.fingerprint.FingerprintManagerCompat.1
            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public void onAuthenticationError(int i, CharSequence charSequence) {
                authenticationCallback.ColorUtilsCompanion(i, charSequence);
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public void onAuthenticationHelp(int i, CharSequence charSequence) {
                authenticationCallback.FlutterError(i, charSequence);
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
                authenticationCallback.IsEnabledMessageCompanion(new AuthenticationResult(FingerprintManagerCompat.FlutterError(Api23Impl.IsEnabledMessage(authenticationResult))));
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public void onAuthenticationFailed() {
                authenticationCallback.IsEnabledMessageCompanion();
            }
        };
    }

    public static class CryptoObject {
        private final Signature ColorUtils;
        private final Cipher ColorUtilsCompanion;
        private final Mac FlutterError;

        public CryptoObject(Signature signature) {
            this.ColorUtils = signature;
            this.ColorUtilsCompanion = null;
            this.FlutterError = null;
        }

        public CryptoObject(Cipher cipher) {
            this.ColorUtilsCompanion = cipher;
            this.ColorUtils = null;
            this.FlutterError = null;
        }

        public CryptoObject(Mac mac) {
            this.FlutterError = mac;
            this.ColorUtilsCompanion = null;
            this.ColorUtils = null;
        }

        public Signature ColorUtils() {
            return this.ColorUtils;
        }

        public Mac IsEnabledMessageCompanion() {
            return this.FlutterError;
        }

        public Cipher FlutterError() {
            return this.ColorUtilsCompanion;
        }
    }

    public static final class AuthenticationResult {
        private final CryptoObject FlutterError;

        public AuthenticationResult(CryptoObject cryptoObject) {
            this.FlutterError = cryptoObject;
        }

        public final CryptoObject IsEnabledMessage() {
            return this.FlutterError;
        }
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static boolean FlutterError(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        static boolean ColorUtilsCompanion(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        static void IsEnabledMessageCompanion(Object obj, Object obj2, android.os.CancellationSignal cancellationSignal, int i, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        static FingerprintManager.CryptoObject IsEnabledMessage(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        public static FingerprintManager IsEnabledMessage(Context context) {
            if (Build.VERSION.SDK_INT == 23) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            if (Build.VERSION.SDK_INT <= 23 || !context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return null;
            }
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }

        public static FingerprintManager.CryptoObject IsEnabledMessageCompanion(CryptoObject cryptoObject) {
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.FlutterError() != null) {
                return new FingerprintManager.CryptoObject(cryptoObject.FlutterError());
            }
            if (cryptoObject.ColorUtils() != null) {
                return new FingerprintManager.CryptoObject(cryptoObject.ColorUtils());
            }
            if (cryptoObject.IsEnabledMessageCompanion() != null) {
                return new FingerprintManager.CryptoObject(cryptoObject.IsEnabledMessageCompanion());
            }
            return null;
        }

        public static CryptoObject ColorUtils(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new CryptoObject(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new CryptoObject(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new CryptoObject(cryptoObject.getMac());
            }
            return null;
        }
    }
}
