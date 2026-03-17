package br.com.xpinc.stock.analysis.watchlist.create.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class StockAnalysisWatchlistCreateAnalyticsImpl_Factory implements Factory<StockAnalysisWatchlistCreateAnalyticsImpl> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Analytics> ColorUtilsCompanion;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        StockAnalysisWatchlistCreateAnalyticsImpl stockAnalysisWatchlistCreateAnalyticsImplColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return stockAnalysisWatchlistCreateAnalyticsImplColorUtilsCompanion;
    }

    private StockAnalysisWatchlistCreateAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private StockAnalysisWatchlistCreateAnalyticsImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        StockAnalysisWatchlistCreateAnalyticsImpl stockAnalysisWatchlistCreateAnalyticsImpl = new StockAnalysisWatchlistCreateAnalyticsImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockAnalysisWatchlistCreateAnalyticsImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockAnalysisWatchlistCreateAnalyticsImpl_Factory IsEnabledMessageCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        StockAnalysisWatchlistCreateAnalyticsImpl_Factory stockAnalysisWatchlistCreateAnalyticsImpl_Factory = new StockAnalysisWatchlistCreateAnalyticsImpl_Factory(provider, provider2);
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockAnalysisWatchlistCreateAnalyticsImpl_Factory;
    }
}
