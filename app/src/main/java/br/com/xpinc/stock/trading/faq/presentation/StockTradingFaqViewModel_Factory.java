package br.com.xpinc.stock.trading.faq.presentation;

import br.com.xpinc.stock.trading.faq.domain.StockTradingFaqAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingFaqViewModel_Factory implements Factory<StockTradingFaqViewModel> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<String> FlutterError;
    private final Provider<StockTradingFaqAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        StockTradingFaqViewModel stockTradingFaqViewModelColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtils + 91;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return stockTradingFaqViewModelColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private StockTradingFaqViewModel_Factory(Provider<String> provider, Provider<StockTradingFaqAnalytics> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private StockTradingFaqViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        StockTradingFaqViewModel stockTradingFaqViewModel = new StockTradingFaqViewModel(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 15 / 0;
        }
        return stockTradingFaqViewModel;
    }

    public static StockTradingFaqViewModel_Factory ColorUtilsCompanion(Provider<String> provider, Provider<StockTradingFaqAnalytics> provider2) {
        int i = 2 % 2;
        StockTradingFaqViewModel_Factory stockTradingFaqViewModel_Factory = new StockTradingFaqViewModel_Factory(provider, provider2);
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingFaqViewModel_Factory;
    }
}
