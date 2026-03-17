package br.com.xpinc.stock.trading.newturbotrade.domain;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingTurboAnalyticsImpl_Factory implements Factory<StockTradingTurboAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IAnalytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTurboAnalyticsImpl stockTradingTurboAnalyticsImplColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingTurboAnalyticsImplColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingTurboAnalyticsImpl_Factory(Provider<IAnalytics> provider) {
        this.IsEnabledMessage = provider;
    }

    private StockTradingTurboAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        StockTradingTurboAnalyticsImpl stockTradingTurboAnalyticsImpl = new StockTradingTurboAnalyticsImpl(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTurboAnalyticsImpl;
    }

    public static StockTradingTurboAnalyticsImpl_Factory ColorUtilsCompanion(Provider<IAnalytics> provider) {
        int i = 2 % 2;
        StockTradingTurboAnalyticsImpl_Factory stockTradingTurboAnalyticsImpl_Factory = new StockTradingTurboAnalyticsImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 6 / 0;
        }
        return stockTradingTurboAnalyticsImpl_Factory;
    }
}
