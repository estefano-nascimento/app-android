package br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepository;
import br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisWatchlistCreateAnalytics;
import br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisWatchlistCreateInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAnalysisWatchlistCreateViewModel_Factory implements Factory<StockAnalysisWatchlistCreateViewModel> {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<StockAnalysisWatchlistCreateInteractor> ColorUtils;
    private final Provider<CrashReporter> ColorUtilsCompanion;
    private final Provider<StockAnalysisWatchlistCreateAnalytics> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<StockAnalysisWatchlistCreateRepository> ToggleMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 33;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return stockAnalysisWatchlistCreateViewModelIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockAnalysisWatchlistCreateViewModel_Factory(Provider<StockAnalysisWatchlistCreateRepository> provider, Provider<StockAnalysisWatchlistCreateAnalytics> provider2, Provider<CrashReporter> provider3, Provider<StockAnalysisWatchlistCreateInteractor> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6) {
        this.ToggleMessage = provider;
        this.FlutterError = provider2;
        this.ColorUtilsCompanion = provider3;
        this.ColorUtils = provider4;
        this.IsEnabledMessage = provider5;
        this.IsEnabledMessageCompanion = provider6;
    }

    private StockAnalysisWatchlistCreateViewModel IsEnabledMessage() {
        int i = 2 % 2;
        StockAnalysisWatchlistCreateViewModel stockAnalysisWatchlistCreateViewModel = new StockAnalysisWatchlistCreateViewModel(this.ToggleMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = Messages_gKt + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockAnalysisWatchlistCreateViewModel;
    }

    public static StockAnalysisWatchlistCreateViewModel_Factory FlutterError(Provider<StockAnalysisWatchlistCreateRepository> provider, Provider<StockAnalysisWatchlistCreateAnalytics> provider2, Provider<CrashReporter> provider3, Provider<StockAnalysisWatchlistCreateInteractor> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6) {
        int i = 2 % 2;
        StockAnalysisWatchlistCreateViewModel_Factory stockAnalysisWatchlistCreateViewModel_Factory = new StockAnalysisWatchlistCreateViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = Messages_gKt + 73;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockAnalysisWatchlistCreateViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
