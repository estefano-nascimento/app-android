package br.com.xpinc.stock.analysis.watchlist.ordination.presentation;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.analysis.watchlist.ordination.data.WatchlistOrdinationRepository;
import br.com.xpinc.stock.analysis.watchlist.ordination.domain.WatchlistOrdinationAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistOrdinationViewModel_Factory implements Factory<WatchlistOrdinationViewModel> {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<CrashReporter> ColorUtilsCompanion;
    private final Provider<WatchlistOrdinationAnalytics> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<WatchlistOrdinationRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private WatchlistOrdinationViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<WatchlistOrdinationAnalytics> provider3, Provider<CrashReporter> provider4, Provider<WatchlistOrdinationRepository> provider5) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
        this.ColorUtilsCompanion = provider4;
        this.IsEnabledMessageCompanion = provider5;
    }

    private WatchlistOrdinationViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        WatchlistOrdinationViewModel watchlistOrdinationViewModel = new WatchlistOrdinationViewModel(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ToggleMessage + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return watchlistOrdinationViewModel;
    }

    public static WatchlistOrdinationViewModel_Factory IsEnabledMessage(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<WatchlistOrdinationAnalytics> provider3, Provider<CrashReporter> provider4, Provider<WatchlistOrdinationRepository> provider5) {
        int i = 2 % 2;
        WatchlistOrdinationViewModel_Factory watchlistOrdinationViewModel_Factory = new WatchlistOrdinationViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessage + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return watchlistOrdinationViewModel_Factory;
    }
}
