package br.com.xpinc.stock.trading.simpletrading.domain;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingSimpleTradeAnalyticsImpl_Factory implements Factory<StockTradingSimpleTradeAnalyticsImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<IAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSimpleTradeAnalyticsImpl stockTradingSimpleTradeAnalyticsImplIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingSimpleTradeAnalyticsImplIsEnabledMessage;
    }

    private StockTradingSimpleTradeAnalyticsImpl_Factory(Provider<IAnalytics> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private StockTradingSimpleTradeAnalyticsImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingSimpleTradeAnalyticsImpl stockTradingSimpleTradeAnalyticsImpl = new StockTradingSimpleTradeAnalyticsImpl(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingSimpleTradeAnalyticsImpl;
    }

    public static StockTradingSimpleTradeAnalyticsImpl_Factory FlutterError(Provider<IAnalytics> provider) {
        int i = 2 % 2;
        StockTradingSimpleTradeAnalyticsImpl_Factory stockTradingSimpleTradeAnalyticsImpl_Factory = new StockTradingSimpleTradeAnalyticsImpl_Factory(provider);
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingSimpleTradeAnalyticsImpl_Factory;
        }
        throw null;
    }
}
