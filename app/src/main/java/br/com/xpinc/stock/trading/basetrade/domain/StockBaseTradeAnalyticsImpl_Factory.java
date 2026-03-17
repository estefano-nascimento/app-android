package br.com.xpinc.stock.trading.basetrade.domain;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeAnalyticsImpl_Factory implements Factory<StockBaseTradeAnalyticsImpl> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IAnalytics> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockBaseTradeAnalyticsImpl stockBaseTradeAnalyticsImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockBaseTradeAnalyticsImplColorUtilsCompanion;
    }

    private StockBaseTradeAnalyticsImpl_Factory(Provider<IAnalytics> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockBaseTradeAnalyticsImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        StockBaseTradeAnalyticsImpl stockBaseTradeAnalyticsImpl = new StockBaseTradeAnalyticsImpl(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockBaseTradeAnalyticsImpl;
    }

    public static StockBaseTradeAnalyticsImpl_Factory FlutterError(Provider<IAnalytics> provider) {
        int i = 2 % 2;
        StockBaseTradeAnalyticsImpl_Factory stockBaseTradeAnalyticsImpl_Factory = new StockBaseTradeAnalyticsImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stockBaseTradeAnalyticsImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
