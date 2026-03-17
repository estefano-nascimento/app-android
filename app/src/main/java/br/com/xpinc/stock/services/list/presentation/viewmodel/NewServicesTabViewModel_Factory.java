package br.com.xpinc.stock.services.list.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics;
import br.com.xpinc.stock.services.list.domain.NewServicesTabInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NewServicesTabViewModel_Factory implements Factory<NewServicesTabViewModel> {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<RemoteConfigRepository> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<NewServicesTabAnalytics> IsEnabledMessage;
    private final Provider<NewServicesTabInteractor> IsEnabledMessageCompanion;
    private final Provider<CrashReporter> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        NewServicesTabViewModel newServicesTabViewModelColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            newServicesTabViewModelColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 68 / 0;
        } else {
            newServicesTabViewModelColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = WakelockPlusApi + 69;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
        return newServicesTabViewModelColorUtilsCompanion;
    }

    private NewServicesTabViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<NewServicesTabAnalytics> provider3, Provider<NewServicesTabInteractor> provider4, Provider<RemoteConfigRepository> provider5, Provider<CrashReporter> provider6) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessage = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.ColorUtilsCompanion = provider5;
        this.ToggleMessageCompanion = provider6;
    }

    private NewServicesTabViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        NewServicesTabViewModel newServicesTabViewModel = new NewServicesTabViewModel(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ToggleMessageCompanion.get());
        int i2 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return newServicesTabViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static NewServicesTabViewModel_Factory FlutterError(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<NewServicesTabAnalytics> provider3, Provider<NewServicesTabInteractor> provider4, Provider<RemoteConfigRepository> provider5, Provider<CrashReporter> provider6) {
        int i = 2 % 2;
        NewServicesTabViewModel_Factory newServicesTabViewModel_Factory = new NewServicesTabViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return newServicesTabViewModel_Factory;
        }
        throw null;
    }
}
