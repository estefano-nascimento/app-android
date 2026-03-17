package br.com.xpinc.stock.analysis.watchlist.create.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAnalysisSymbolSearchAnalyticsImpl_Factory implements Factory<StockAnalysisSymbolSearchAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Analytics> ColorUtils;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        StockAnalysisSymbolSearchAnalyticsImpl stockAnalysisSymbolSearchAnalyticsImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = FlutterError + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return stockAnalysisSymbolSearchAnalyticsImplIsEnabledMessageCompanion;
    }

    private StockAnalysisSymbolSearchAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
    }

    private StockAnalysisSymbolSearchAnalyticsImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockAnalysisSymbolSearchAnalyticsImpl stockAnalysisSymbolSearchAnalyticsImpl = new StockAnalysisSymbolSearchAnalyticsImpl(this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockAnalysisSymbolSearchAnalyticsImpl;
        }
        throw null;
    }

    public static StockAnalysisSymbolSearchAnalyticsImpl_Factory FlutterError(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        StockAnalysisSymbolSearchAnalyticsImpl_Factory stockAnalysisSymbolSearchAnalyticsImpl_Factory = new StockAnalysisSymbolSearchAnalyticsImpl_Factory(provider, provider2);
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockAnalysisSymbolSearchAnalyticsImpl_Factory;
        }
        throw null;
    }
}
