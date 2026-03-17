package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.data.WatchlistDetailTabInteractor;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.domain.IWatchlistDetailTabAnalytics;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailTabViewModel_Factory implements Factory<WatchlistDetailTabViewModel> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<RemoteConfigRepository> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<IWatchlistDetailTabAnalytics> FlutterError;
    private final Provider<WatchlistDetailTabInteractor> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<CrashReporter> Messages_gKt;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        WatchlistDetailTabViewModel watchlistDetailTabViewModelFlutterError = FlutterError();
        int i3 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return watchlistDetailTabViewModelFlutterError;
        }
        throw null;
    }

    private WatchlistDetailTabViewModel_Factory(Provider<WatchlistDetailTabInteractor> provider, Provider<IWatchlistDetailTabAnalytics> provider2, Provider<CrashReporter> provider3, Provider<RemoteConfigRepository> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
        this.Messages_gKt = provider3;
        this.ColorUtils = provider4;
        this.IsEnabledMessageCompanion = provider5;
        this.ColorUtilsCompanion = provider6;
    }

    private WatchlistDetailTabViewModel FlutterError() {
        int i = 2 % 2;
        WatchlistDetailTabViewModel watchlistDetailTabViewModel = new WatchlistDetailTabViewModel(this.IsEnabledMessage.get(), this.FlutterError.get(), this.Messages_gKt.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApiCompanion + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetailTabViewModel;
    }

    public static WatchlistDetailTabViewModel_Factory IsEnabledMessageCompanion(Provider<WatchlistDetailTabInteractor> provider, Provider<IWatchlistDetailTabAnalytics> provider2, Provider<CrashReporter> provider3, Provider<RemoteConfigRepository> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6) {
        int i = 2 % 2;
        WatchlistDetailTabViewModel_Factory watchlistDetailTabViewModel_Factory = new WatchlistDetailTabViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = WakelockPlusApiCompanion + 113;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 65 / 0;
        }
        return watchlistDetailTabViewModel_Factory;
    }
}
