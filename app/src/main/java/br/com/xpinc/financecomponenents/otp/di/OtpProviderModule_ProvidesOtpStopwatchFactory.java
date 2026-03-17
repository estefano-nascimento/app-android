package br.com.xpinc.financecomponenents.otp.di;

import br.com.xpinc.financecomponenents.otp.ICoroutineOtpStopWatch;
import br.com.xpinc.financecomponenents.otp.OtpProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class OtpProviderModule_ProvidesOtpStopwatchFactory implements Factory<ICoroutineOtpStopWatch> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final OtpProviderModule ColorUtilsCompanion;
    private final Provider<OtpProvider> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ICoroutineOtpStopWatch iCoroutineOtpStopWatchIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iCoroutineOtpStopWatchIsEnabledMessage;
    }

    private ICoroutineOtpStopWatch IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ICoroutineOtpStopWatch iCoroutineOtpStopWatchIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iCoroutineOtpStopWatchIsEnabledMessageCompanion;
    }

    private static ICoroutineOtpStopWatch IsEnabledMessageCompanion(OtpProviderModule otpProviderModule, OtpProvider otpProvider) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ICoroutineOtpStopWatch iCoroutineOtpStopWatch = (ICoroutineOtpStopWatch) Preconditions.IsEnabledMessage(otpProviderModule.ColorUtilsCompanion(otpProvider), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return iCoroutineOtpStopWatch;
        }
        throw null;
    }
}
