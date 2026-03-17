package br.com.xpinc.financecomponenents.otp;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CoroutineOtpStopwatchImpl_Factory implements Factory<CoroutineOtpStopwatchImpl> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<OtpProvider> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        CoroutineOtpStopwatchImpl coroutineOtpStopwatchImplColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 83;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return coroutineOtpStopwatchImplColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private CoroutineOtpStopwatchImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        CoroutineOtpStopwatchImpl coroutineOtpStopwatchImpl = new CoroutineOtpStopwatchImpl(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return coroutineOtpStopwatchImpl;
    }
}
