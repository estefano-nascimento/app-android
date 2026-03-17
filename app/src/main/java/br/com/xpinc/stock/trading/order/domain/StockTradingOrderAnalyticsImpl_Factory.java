package br.com.xpinc.stock.trading.order.domain;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderAnalyticsImpl_Factory implements Factory<StockTradingOrderAnalyticsImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<IAnalytics> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderAnalyticsImpl stockTradingOrderAnalyticsImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return stockTradingOrderAnalyticsImplColorUtilsCompanion;
    }

    private StockTradingOrderAnalyticsImpl_Factory(Provider<IAnalytics> provider) {
        this.ColorUtils = provider;
    }

    private StockTradingOrderAnalyticsImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        StockTradingOrderAnalyticsImpl stockTradingOrderAnalyticsImpl = new StockTradingOrderAnalyticsImpl(this.ColorUtils.get());
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 1 / 0;
        }
        return stockTradingOrderAnalyticsImpl;
    }

    public static StockTradingOrderAnalyticsImpl_Factory ColorUtils(Provider<IAnalytics> provider) {
        int i = 2 % 2;
        StockTradingOrderAnalyticsImpl_Factory stockTradingOrderAnalyticsImpl_Factory = new StockTradingOrderAnalyticsImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderAnalyticsImpl_Factory;
    }
}
