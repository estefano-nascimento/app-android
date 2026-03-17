package br.com.xpinc.stock.trading.externalorder.domain;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingExternalOrderAnalyticsImpl_Factory implements Factory<StockTradingExternalOrderAnalyticsImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<IAnalytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private StockTradingExternalOrderAnalyticsImpl_Factory(Provider<IAnalytics> provider) {
        this.FlutterError = provider;
    }

    private StockTradingExternalOrderAnalyticsImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingExternalOrderAnalyticsImpl stockTradingExternalOrderAnalyticsImpl = new StockTradingExternalOrderAnalyticsImpl(this.FlutterError.get());
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingExternalOrderAnalyticsImpl;
    }

    public static StockTradingExternalOrderAnalyticsImpl_Factory ColorUtils(Provider<IAnalytics> provider) {
        int i = 2 % 2;
        StockTradingExternalOrderAnalyticsImpl_Factory stockTradingExternalOrderAnalyticsImpl_Factory = new StockTradingExternalOrderAnalyticsImpl_Factory(provider);
        int i2 = ColorUtils + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingExternalOrderAnalyticsImpl_Factory;
    }
}
