package br.com.xpinc.finance.financecomponents.otp;

import br.com.xpinc.financecomponenents.otp.IRxOtpStopWatch;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class OtpCommand_Factory implements Factory<OtpCommand> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IRxOtpStopWatch> ColorUtilsCompanion;
    private final Provider<SchedulerFacade> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        OtpCommand otpCommandColorUtils = ColorUtils();
        int i3 = ColorUtils + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return otpCommandColorUtils;
    }

    private OtpCommand_Factory(Provider<IReporter> provider, Provider<SchedulerFacade> provider2, Provider<IRxOtpStopWatch> provider3) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
        this.ColorUtilsCompanion = provider3;
    }

    private OtpCommand ColorUtils() {
        int i = 2 % 2;
        OtpCommand otpCommand = new OtpCommand(this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return otpCommand;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static OtpCommand_Factory FlutterError(Provider<IReporter> provider, Provider<SchedulerFacade> provider2, Provider<IRxOtpStopWatch> provider3) {
        int i = 2 % 2;
        OtpCommand_Factory otpCommand_Factory = new OtpCommand_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return otpCommand_Factory;
    }
}
