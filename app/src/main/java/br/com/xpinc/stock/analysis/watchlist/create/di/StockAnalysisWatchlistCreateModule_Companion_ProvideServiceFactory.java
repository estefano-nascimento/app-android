package br.com.xpinc.stock.analysis.watchlist.create.di;

import br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateService;
import br.com.xpinc.stock.analysis.watchlist.create.di.StockAnalysisWatchlistCreateModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockAnalysisWatchlistCreateModule_Companion_ProvideServiceFactory implements Factory<StockAnalysisWatchlistCreateService> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtils;
    private final StockAnalysisWatchlistCreateModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockAnalysisWatchlistCreateService stockAnalysisWatchlistCreateServiceFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockAnalysisWatchlistCreateServiceFlutterError;
        }
        throw null;
    }

    private StockAnalysisWatchlistCreateService FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.ColorUtilsCompanion, this.ColorUtils.get());
        }
        FlutterError(this.ColorUtilsCompanion, this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockAnalysisWatchlistCreateService FlutterError(StockAnalysisWatchlistCreateModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockAnalysisWatchlistCreateService stockAnalysisWatchlistCreateService = (StockAnalysisWatchlistCreateService) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return stockAnalysisWatchlistCreateService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
