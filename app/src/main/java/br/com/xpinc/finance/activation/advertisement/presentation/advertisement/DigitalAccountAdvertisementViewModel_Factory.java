package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import br.com.xpinc.finance.activation.advertisement.domain.interactor.IDigitalAccountAdvertisementInteractor;
import br.com.xpinc.finance.activation.advertisement.presentation.analytics.IDigitalAccountAdvertisementAnalytics;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementViewModel_Factory implements Factory<DigitalAccountAdvertisementViewModel> {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    private final Provider<IReporter> ColorUtils;
    private final Provider<SchedulerFacade> ColorUtilsCompanion;
    private final Provider<IDigitalAccountAdvertisementInteractor> FlutterError;
    private final Provider<IDigitalAccountAdvertisementAnalytics> IsEnabledMessage;
    private final Provider<FinanceAntifraudCommand> IsEnabledMessageCompanion;
    private final Provider<IDigitalAccountAdvertisementUIModel> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DigitalAccountAdvertisementViewModel_Factory(Provider<IDigitalAccountAdvertisementAnalytics> provider, Provider<IDigitalAccountAdvertisementInteractor> provider2, Provider<SchedulerFacade> provider3, Provider<IReporter> provider4, Provider<IDigitalAccountAdvertisementUIModel> provider5, Provider<FinanceAntifraudCommand> provider6) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
        this.ColorUtilsCompanion = provider3;
        this.ColorUtils = provider4;
        this.WakelockPlusApi = provider5;
        this.IsEnabledMessageCompanion = provider6;
    }

    private DigitalAccountAdvertisementViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountAdvertisementViewModel digitalAccountAdvertisementViewModel = new DigitalAccountAdvertisementViewModel(this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.WakelockPlusApi.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ToggleMessage + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountAdvertisementViewModel;
    }

    public static DigitalAccountAdvertisementViewModel_Factory ColorUtils(Provider<IDigitalAccountAdvertisementAnalytics> provider, Provider<IDigitalAccountAdvertisementInteractor> provider2, Provider<SchedulerFacade> provider3, Provider<IReporter> provider4, Provider<IDigitalAccountAdvertisementUIModel> provider5, Provider<FinanceAntifraudCommand> provider6) {
        int i = 2 % 2;
        DigitalAccountAdvertisementViewModel_Factory digitalAccountAdvertisementViewModel_Factory = new DigitalAccountAdvertisementViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessage + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountAdvertisementViewModel_Factory;
    }
}
