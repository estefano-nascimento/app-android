package br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.analysis.watchlist.create.domain.SearchQuoteActivityInteractor;
import br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisSymbolSearchAnalytics;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAnalysisWatchlistSymbolSearchViewModel_Factory implements Factory<StockAnalysisWatchlistSymbolSearchViewModel> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<SearchQuoteActivityInteractor> ColorUtils;
    private final Provider<CrashReporter> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<StockAnalysisSymbolSearchAnalytics> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockAnalysisWatchlistSymbolSearchViewModel stockAnalysisWatchlistSymbolSearchViewModelFlutterError = FlutterError();
        int i4 = Messages_gKt + 45;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
        return stockAnalysisWatchlistSymbolSearchViewModelFlutterError;
    }

    private StockAnalysisWatchlistSymbolSearchViewModel_Factory(Provider<SearchQuoteActivityInteractor> provider, Provider<StockAnalysisSymbolSearchAnalytics> provider2, Provider<CrashReporter> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtilsCompanion = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.FlutterError = provider5;
    }

    private StockAnalysisWatchlistSymbolSearchViewModel FlutterError() {
        int i = 2 % 2;
        StockAnalysisWatchlistSymbolSearchViewModel stockAnalysisWatchlistSymbolSearchViewModel = new StockAnalysisWatchlistSymbolSearchViewModel(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = WakelockPlusApiCompanion + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return stockAnalysisWatchlistSymbolSearchViewModel;
    }

    public static StockAnalysisWatchlistSymbolSearchViewModel_Factory IsEnabledMessageCompanion(Provider<SearchQuoteActivityInteractor> provider, Provider<StockAnalysisSymbolSearchAnalytics> provider2, Provider<CrashReporter> provider3, Provider<Scheduler> provider4, Provider<Scheduler> provider5) {
        int i = 2 % 2;
        StockAnalysisWatchlistSymbolSearchViewModel_Factory stockAnalysisWatchlistSymbolSearchViewModel_Factory = new StockAnalysisWatchlistSymbolSearchViewModel_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = WakelockPlusApiCompanion + 25;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return stockAnalysisWatchlistSymbolSearchViewModel_Factory;
        }
        throw null;
    }
}
