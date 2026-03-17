package br.com.xpinc.stock.analysis.watchlist.create.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class StockAnalysisWatchlistCreateRepositoryImpl_Factory implements Factory<StockAnalysisWatchlistCreateRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<StockAnalysisWatchlistCreateService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private StockAnalysisWatchlistCreateRepositoryImpl_Factory(Provider<StockAnalysisWatchlistCreateService> provider) {
        this.ColorUtils = provider;
    }

    private StockAnalysisWatchlistCreateRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockAnalysisWatchlistCreateRepositoryImpl stockAnalysisWatchlistCreateRepositoryImpl = new StockAnalysisWatchlistCreateRepositoryImpl(this.ColorUtils.get());
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockAnalysisWatchlistCreateRepositoryImpl;
    }

    public static StockAnalysisWatchlistCreateRepositoryImpl_Factory FlutterError(Provider<StockAnalysisWatchlistCreateService> provider) {
        int i = 2 % 2;
        StockAnalysisWatchlistCreateRepositoryImpl_Factory stockAnalysisWatchlistCreateRepositoryImpl_Factory = new StockAnalysisWatchlistCreateRepositoryImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockAnalysisWatchlistCreateRepositoryImpl_Factory;
    }
}
