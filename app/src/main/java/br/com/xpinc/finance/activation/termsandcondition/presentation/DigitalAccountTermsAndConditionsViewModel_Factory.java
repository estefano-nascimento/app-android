package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.finance.activation.termsandcondition.domain.IDigitalAccountTermsAndConditionsInteractor;
import br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.IDigitalAccountTermsAndConditionsAnalytics;
import br.com.xpinc.finance.financecomponents.otp.IOtpCommand;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IUUIDGenerationStrategy;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountTermsAndConditionsViewModel_Factory implements Factory<DigitalAccountTermsAndConditionsViewModel> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<IDigitalAccountTermsAndConditionsAnalytics> ColorUtils;
    private final Provider<IOtpCommand> ColorUtilsCompanion;
    private final Provider<IReporter> FlutterError;
    private final Provider<IDigitalAccountTermsAndConditionsInteractor> IsEnabledMessage;
    private final Provider<FinanceAntifraudCommand> IsEnabledMessageCompanion;
    private final Provider<SchedulerFacade> Messages_gKt;
    private final Provider<IDigitalAccountTermsAndConditionsUIModel> ToggleMessage;
    private final Provider<IUUIDGenerationStrategy> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 59;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountTermsAndConditionsViewModelIsEnabledMessage;
    }

    private DigitalAccountTermsAndConditionsViewModel_Factory(Provider<IDigitalAccountTermsAndConditionsInteractor> provider, Provider<SchedulerFacade> provider2, Provider<IDigitalAccountTermsAndConditionsUIModel> provider3, Provider<IDigitalAccountTermsAndConditionsAnalytics> provider4, Provider<FinanceAntifraudCommand> provider5, Provider<IUUIDGenerationStrategy> provider6, Provider<IOtpCommand> provider7, Provider<IReporter> provider8) {
        this.IsEnabledMessage = provider;
        this.Messages_gKt = provider2;
        this.ToggleMessage = provider3;
        this.ColorUtils = provider4;
        this.IsEnabledMessageCompanion = provider5;
        this.WakelockPlusApi = provider6;
        this.ColorUtilsCompanion = provider7;
        this.FlutterError = provider8;
    }

    private DigitalAccountTermsAndConditionsViewModel IsEnabledMessage() {
        int i = 2 % 2;
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = new DigitalAccountTermsAndConditionsViewModel(this.IsEnabledMessage.get(), this.Messages_gKt.get(), this.ToggleMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApi.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountTermsAndConditionsViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountTermsAndConditionsViewModel_Factory FlutterError(Provider<IDigitalAccountTermsAndConditionsInteractor> provider, Provider<SchedulerFacade> provider2, Provider<IDigitalAccountTermsAndConditionsUIModel> provider3, Provider<IDigitalAccountTermsAndConditionsAnalytics> provider4, Provider<FinanceAntifraudCommand> provider5, Provider<IUUIDGenerationStrategy> provider6, Provider<IOtpCommand> provider7, Provider<IReporter> provider8) {
        int i = 2 % 2;
        DigitalAccountTermsAndConditionsViewModel_Factory digitalAccountTermsAndConditionsViewModel_Factory = new DigitalAccountTermsAndConditionsViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = WakelockPlusApiCompanion + 125;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalAccountTermsAndConditionsViewModel_Factory;
        }
        throw null;
    }
}
