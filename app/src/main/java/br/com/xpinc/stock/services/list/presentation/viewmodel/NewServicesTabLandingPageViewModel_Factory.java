package br.com.xpinc.stock.services.list.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics;
import br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NewServicesTabLandingPageViewModel_Factory implements Factory<NewServicesTabLandingPageViewModel> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private final Provider<NewServicesTabAnalytics> ColorUtils;
    private final Provider<RemoteConfigRepository> ColorUtilsCompanion;
    private final Provider<NewServicesTabLandingPageInteractor> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<CrashReporter> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModelColorUtils = ColorUtils();
        int i3 = ToggleMessageCompanion + 49;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return newServicesTabLandingPageViewModelColorUtils;
    }

    private NewServicesTabLandingPageViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<NewServicesTabAnalytics> provider3, Provider<NewServicesTabLandingPageInteractor> provider4, Provider<RemoteConfigRepository> provider5, Provider<CrashReporter> provider6) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
        this.FlutterError = provider4;
        this.ColorUtilsCompanion = provider5;
        this.WakelockPlusApiCompanion = provider6;
    }

    private NewServicesTabLandingPageViewModel ColorUtils() {
        int i = 2 % 2;
        NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel = new NewServicesTabLandingPageViewModel(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.WakelockPlusApiCompanion.get());
        int i2 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return newServicesTabLandingPageViewModel;
    }

    public static NewServicesTabLandingPageViewModel_Factory ColorUtilsCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<NewServicesTabAnalytics> provider3, Provider<NewServicesTabLandingPageInteractor> provider4, Provider<RemoteConfigRepository> provider5, Provider<CrashReporter> provider6) {
        int i = 2 % 2;
        NewServicesTabLandingPageViewModel_Factory newServicesTabLandingPageViewModel_Factory = new NewServicesTabLandingPageViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return newServicesTabLandingPageViewModel_Factory;
    }
}
