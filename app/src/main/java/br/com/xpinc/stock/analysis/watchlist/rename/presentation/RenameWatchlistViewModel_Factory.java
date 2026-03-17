package br.com.xpinc.stock.analysis.watchlist.rename.presentation;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.analysis.watchlist.rename.data.RenameWatchlistRepository;
import br.com.xpinc.stock.analysis.watchlist.rename.domain.RenameWatchlistAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RenameWatchlistViewModel_Factory implements Factory<RenameWatchlistViewModel> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<RenameWatchlistAnalytics> ColorUtilsCompanion;
    private final Provider<RenameWatchlistRepository> FlutterError;
    private final Provider<CrashReporter> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        RenameWatchlistViewModel renameWatchlistViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return renameWatchlistViewModelIsEnabledMessage;
    }

    private RenameWatchlistViewModel_Factory(Provider<RenameWatchlistRepository> provider, Provider<RenameWatchlistAnalytics> provider2, Provider<CrashReporter> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtils = provider4;
        this.IsEnabledMessageCompanion = provider5;
    }

    private RenameWatchlistViewModel IsEnabledMessage() {
        int i = 2 % 2;
        RenameWatchlistViewModel renameWatchlistViewModel = new RenameWatchlistViewModel(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return renameWatchlistViewModel;
        }
        throw null;
    }

    public static RenameWatchlistViewModel_Factory ColorUtils(Provider<RenameWatchlistRepository> provider, Provider<RenameWatchlistAnalytics> provider2, Provider<CrashReporter> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        int i = 2 % 2;
        RenameWatchlistViewModel_Factory renameWatchlistViewModel_Factory = new RenameWatchlistViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 79 / 0;
        }
        return renameWatchlistViewModel_Factory;
    }
}
