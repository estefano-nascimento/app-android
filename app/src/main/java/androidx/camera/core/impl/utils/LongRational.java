package androidx.camera.core.impl.utils;

import com.google.android.recaptcha.RecaptchaDefinitions;

/* JADX INFO: loaded from: classes6.dex */
public final class LongRational {
    final long FlutterError;
    final long IsEnabledMessage;

    public LongRational(long j, long j2) {
        this.FlutterError = j;
        this.IsEnabledMessage = j2;
    }

    LongRational(double d) {
        this((long) (d * 10000.0d), RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.FlutterError);
        sb.append("/");
        sb.append(this.IsEnabledMessage);
        return sb.toString();
    }
}
