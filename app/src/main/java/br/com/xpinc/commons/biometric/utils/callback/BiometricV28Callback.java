package br.com.xpinc.commons.biometric.utils.callback;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/commons/biometric/utils/callback/BiometricV28Callback;", "Landroid/hardware/biometrics/BiometricPrompt$AuthenticationCallback;", "Landroid/hardware/biometrics/BiometricPrompt$AuthenticationResult;", "p0", "", "onAuthenticationSucceeded", "(Landroid/hardware/biometrics/BiometricPrompt$AuthenticationResult;)V", "", "", "p1", "onAuthenticationError", "(ILjava/lang/CharSequence;)V", "onAuthenticationFailed", "()V", "Lbr/com/xpinc/commons/biometric/utils/callback/BiometricCallback;", "IsEnabledMessage", "Lbr/com/xpinc/commons/biometric/utils/callback/BiometricCallback;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometricV28Callback extends BiometricPrompt$AuthenticationCallback {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final BiometricCallback IsEnabledMessage;

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAuthenticationSucceeded(p0);
        int i4 = FlutterError + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void onAuthenticationError(int p0, CharSequence p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            super.onAuthenticationError(p0, p1);
        } else {
            super.onAuthenticationError(p0, p1);
        }
        int i3 = FlutterError + 57;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void onAuthenticationFailed() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            super.onAuthenticationFailed();
        } else {
            super.onAuthenticationFailed();
            throw null;
        }
    }
}
