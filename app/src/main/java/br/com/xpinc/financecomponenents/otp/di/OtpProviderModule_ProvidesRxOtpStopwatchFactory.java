package br.com.xpinc.financecomponenents.otp.di;

import br.com.xpinc.financecomponenents.otp.IRxOtpStopWatch;
import br.com.xpinc.financecomponenents.otp.OtpProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class OtpProviderModule_ProvidesRxOtpStopwatchFactory implements Factory<IRxOtpStopWatch> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final OtpProviderModule FlutterError;
    private final Provider<OtpProvider> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IRxOtpStopWatch iRxOtpStopWatchIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iRxOtpStopWatchIsEnabledMessageCompanion;
    }

    private OtpProviderModule_ProvidesRxOtpStopwatchFactory(OtpProviderModule otpProviderModule, Provider<OtpProvider> provider) {
        this.FlutterError = otpProviderModule;
        this.IsEnabledMessageCompanion = provider;
    }

    private IRxOtpStopWatch IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IRxOtpStopWatch iRxOtpStopWatchFlutterError = FlutterError(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iRxOtpStopWatchFlutterError;
        }
        throw null;
    }

    public static OtpProviderModule_ProvidesRxOtpStopwatchFactory IsEnabledMessage(OtpProviderModule otpProviderModule, Provider<OtpProvider> provider) {
        int i = 2 % 2;
        OtpProviderModule_ProvidesRxOtpStopwatchFactory otpProviderModule_ProvidesRxOtpStopwatchFactory = new OtpProviderModule_ProvidesRxOtpStopwatchFactory(otpProviderModule, provider);
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return otpProviderModule_ProvidesRxOtpStopwatchFactory;
        }
        throw null;
    }

    private static IRxOtpStopWatch FlutterError(OtpProviderModule otpProviderModule, OtpProvider otpProvider) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IRxOtpStopWatch iRxOtpStopWatch = (IRxOtpStopWatch) Preconditions.IsEnabledMessage(otpProviderModule.IsEnabledMessage(otpProvider), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 21 / 0;
        }
        int i5 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return iRxOtpStopWatch;
        }
        throw null;
    }
}
