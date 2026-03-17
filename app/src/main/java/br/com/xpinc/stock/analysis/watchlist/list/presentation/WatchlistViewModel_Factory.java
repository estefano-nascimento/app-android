package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics;
import br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistViewModel_Factory implements Factory<WatchlistViewModel> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<WatchlistAnalytics> FlutterError;
    private final Provider<PublishSubject<Boolean>> IsEnabledMessage;
    private final Provider<WatchlistInteractor> IsEnabledMessageCompanion;
    private final Provider<CrashReporter> Messages_gKt;
    private final Provider<RemoteConfigRepository> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        WatchlistViewModel watchlistViewModelColorUtils = ColorUtils();
        int i3 = ToggleMessage + 23;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return watchlistViewModelColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private WatchlistViewModel_Factory(Provider<WatchlistInteractor> provider, Provider<WatchlistAnalytics> provider2, Provider<CrashReporter> provider3, Provider<RemoteConfigRepository> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<PublishSubject<Boolean>> provider7) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
        this.Messages_gKt = provider3;
        this.ToggleMessageCompanion = provider4;
        this.ColorUtils = provider5;
        this.ColorUtilsCompanion = provider6;
        this.IsEnabledMessage = provider7;
    }

    private WatchlistViewModel ColorUtils() {
        int i = 2 % 2;
        WatchlistViewModel watchlistViewModel = new WatchlistViewModel(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.Messages_gKt.get(), this.ToggleMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApiCompanion + 41;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return watchlistViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static WatchlistViewModel_Factory IsEnabledMessage(Provider<WatchlistInteractor> provider, Provider<WatchlistAnalytics> provider2, Provider<CrashReporter> provider3, Provider<RemoteConfigRepository> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<PublishSubject<Boolean>> provider7) {
        int i = 2 % 2;
        WatchlistViewModel_Factory watchlistViewModel_Factory = new WatchlistViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = WakelockPlusApiCompanion + 35;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 3 / 0;
        }
        return watchlistViewModel_Factory;
    }
}
