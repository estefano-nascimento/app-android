package br.com.xpinc.stock.trading.termtrading.domain;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingTermTradeAnalyticsImpl_Factory implements Factory<StockTradingTermTradeAnalyticsImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IAnalytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeAnalyticsImpl stockTradingTermTradeAnalyticsImplColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingTermTradeAnalyticsImplColorUtils;
    }

    private StockTradingTermTradeAnalyticsImpl_Factory(Provider<IAnalytics> provider) {
        this.IsEnabledMessage = provider;
    }

    private StockTradingTermTradeAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        StockTradingTermTradeAnalyticsImpl stockTradingTermTradeAnalyticsImpl = new StockTradingTermTradeAnalyticsImpl(this.IsEnabledMessage.get());
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTermTradeAnalyticsImpl;
    }

    public static StockTradingTermTradeAnalyticsImpl_Factory IsEnabledMessage(Provider<IAnalytics> provider) {
        int i = 2 % 2;
        StockTradingTermTradeAnalyticsImpl_Factory stockTradingTermTradeAnalyticsImpl_Factory = new StockTradingTermTradeAnalyticsImpl_Factory(provider);
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTermTradeAnalyticsImpl_Factory;
    }
}
