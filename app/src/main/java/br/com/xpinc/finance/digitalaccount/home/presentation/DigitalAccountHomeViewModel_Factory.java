package br.com.xpinc.finance.digitalaccount.home.presentation;

import br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle;
import br.com.xpinc.finance.digitalaccount.home.domain.interactor.IDigitalAccountHomeInteractor;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel;
import br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics;
import br.com.xpinc.finance.financecomponents.allowlist.pix.IPixFeatureFlag;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountHomeViewModel_Factory implements Factory<DigitalAccountHomeViewModel> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<IPixFeatureFlag> ColorUtils;
    private final Provider<IReporter> ColorUtilsCompanion;
    private final Provider<IDigitalAccountHomeInteractor> FlutterError;
    private final Provider<IDigitalAccountHomeAnalytics> IsEnabledMessage;
    private final Provider<IOverdraftFeatureToggle> IsEnabledMessageCompanion;
    private final Provider<SchedulerFacade> ToggleMessage;
    private final Provider<IDigitalAccountHomeUIModel> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeViewModel digitalAccountHomeViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountHomeViewModelIsEnabledMessage;
    }

    private DigitalAccountHomeViewModel_Factory(Provider<IReporter> provider, Provider<IDigitalAccountHomeInteractor> provider2, Provider<SchedulerFacade> provider3, Provider<IDigitalAccountHomeUIModel> provider4, Provider<IPixFeatureFlag> provider5, Provider<IDigitalAccountHomeAnalytics> provider6, Provider<IOverdraftFeatureToggle> provider7) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.ToggleMessage = provider3;
        this.WakelockPlusApiCompanion = provider4;
        this.ColorUtils = provider5;
        this.IsEnabledMessage = provider6;
        this.IsEnabledMessageCompanion = provider7;
    }

    private DigitalAccountHomeViewModel IsEnabledMessage() {
        int i = 2 % 2;
        DigitalAccountHomeViewModel digitalAccountHomeViewModel = new DigitalAccountHomeViewModel(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ToggleMessage.get(), this.WakelockPlusApiCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = WakelockPlusApi + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalAccountHomeViewModel;
        }
        throw null;
    }

    public static DigitalAccountHomeViewModel_Factory FlutterError(Provider<IReporter> provider, Provider<IDigitalAccountHomeInteractor> provider2, Provider<SchedulerFacade> provider3, Provider<IDigitalAccountHomeUIModel> provider4, Provider<IPixFeatureFlag> provider5, Provider<IDigitalAccountHomeAnalytics> provider6, Provider<IOverdraftFeatureToggle> provider7) {
        int i = 2 % 2;
        DigitalAccountHomeViewModel_Factory digitalAccountHomeViewModel_Factory = new DigitalAccountHomeViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ToggleMessageCompanion + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountHomeViewModel_Factory;
    }
}
