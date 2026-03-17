package br.com.xpinc.financecomponenents.otp;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class OtpProviderMockImpl_Factory implements Factory<OtpProviderMockImpl> {
    private static final OtpProviderMockImpl_Factory ColorUtils = new OtpProviderMockImpl_Factory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OtpProviderMockImpl otpProviderMockImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        return otpProviderMockImplIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static OtpProviderMockImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        OtpProviderMockImpl otpProviderMockImpl = new OtpProviderMockImpl();
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return otpProviderMockImpl;
    }
}
