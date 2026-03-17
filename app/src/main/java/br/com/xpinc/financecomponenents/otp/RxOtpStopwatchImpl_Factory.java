package br.com.xpinc.financecomponenents.otp;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class RxOtpStopwatchImpl_Factory implements Factory<RxOtpStopwatchImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<OtpProvider> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RxOtpStopwatchImpl rxOtpStopwatchImplFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 47;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return rxOtpStopwatchImplFlutterError;
        }
        throw null;
    }

    private RxOtpStopwatchImpl FlutterError() {
        int i = 2 % 2;
        RxOtpStopwatchImpl rxOtpStopwatchImpl = new RxOtpStopwatchImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return rxOtpStopwatchImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
