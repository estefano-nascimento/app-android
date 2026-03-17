package androidx.biometric;

import android.hardware.biometrics.BiometricPrompt;
import androidx.biometric.BiometricPrompt;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat;

/* JADX INFO: loaded from: classes6.dex */
class AuthenticationCallbackProvider {
    final Listener ColorUtilsCompanion;
    android.hardware.biometrics.BiometricPrompt$AuthenticationCallback FlutterError;
    FingerprintManagerCompat.AuthenticationCallback IsEnabledMessage;

    static class Listener {
        void ColorUtilsCompanion(CharSequence charSequence) {
        }

        void FlutterError(int i, CharSequence charSequence) {
        }

        void IsEnabledMessage(BiometricPrompt.AuthenticationResult authenticationResult) {
        }

        void IsEnabledMessageCompanion() {
        }

        Listener() {
        }
    }

    AuthenticationCallbackProvider(Listener listener) {
        this.ColorUtilsCompanion = listener;
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static int cg_(BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getAuthenticationType();
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static android.hardware.biometrics.BiometricPrompt$AuthenticationCallback ce_(final Listener listener) {
            return new android.hardware.biometrics.BiometricPrompt$AuthenticationCallback() { // from class: androidx.biometric.AuthenticationCallbackProvider.Api28Impl.1
                public void onAuthenticationHelp(int i, CharSequence charSequence) {
                }

                public void onAuthenticationError(int i, CharSequence charSequence) {
                    listener.FlutterError(i, charSequence);
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void onAuthenticationSucceeded(android.hardware.biometrics.BiometricPrompt.AuthenticationResult r4) {
                    /*
                        r3 = this;
                        if (r4 == 0) goto Lb
                        android.hardware.biometrics.BiometricPrompt$CryptoObject r0 = androidx.biometric.AuthenticationCallbackProvider.Api28Impl.cf_(r4)
                        androidx.biometric.BiometricPrompt$CryptoObject r0 = androidx.biometric.CryptoObjectUtils.cx_(r0)
                        goto Lc
                    Lb:
                        r0 = 0
                    Lc:
                        int r1 = android.os.Build.VERSION.SDK_INT
                        r2 = 30
                        if (r1 < r2) goto L19
                        if (r4 == 0) goto L21
                        int r4 = androidx.biometric.AuthenticationCallbackProvider.Api30Impl.cg_(r4)
                        goto L22
                    L19:
                        int r4 = android.os.Build.VERSION.SDK_INT
                        r1 = 29
                        if (r4 == r1) goto L21
                        r4 = 2
                        goto L22
                    L21:
                        r4 = -1
                    L22:
                        androidx.biometric.BiometricPrompt$AuthenticationResult r1 = new androidx.biometric.BiometricPrompt$AuthenticationResult
                        r1.<init>(r0, r4)
                        androidx.biometric.AuthenticationCallbackProvider$Listener r4 = r1
                        r4.IsEnabledMessage(r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.biometric.AuthenticationCallbackProvider.Api28Impl.AnonymousClass1.onAuthenticationSucceeded(android.hardware.biometrics.BiometricPrompt$AuthenticationResult):void");
                }

                public void onAuthenticationFailed() {
                    listener.IsEnabledMessageCompanion();
                }
            };
        }

        static BiometricPrompt.CryptoObject cf_(BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getCryptoObject();
        }
    }
}
