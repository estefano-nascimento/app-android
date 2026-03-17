package br.com.xpinc.stock.trading.faq.domain;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingFaqAnalyticsImpl_Factory implements Factory<StockTradingFaqAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<IAnalytics> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        StockTradingFaqAnalyticsImpl stockTradingFaqAnalyticsImplColorUtils = ColorUtils();
        int i3 = FlutterError + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return stockTradingFaqAnalyticsImplColorUtils;
        }
        throw null;
    }

    private StockTradingFaqAnalyticsImpl_Factory(Provider<IAnalytics> provider) {
        this.ColorUtils = provider;
    }

    private StockTradingFaqAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        StockTradingFaqAnalyticsImpl stockTradingFaqAnalyticsImpl = new StockTradingFaqAnalyticsImpl(this.ColorUtils.get());
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 81 / 0;
        }
        return stockTradingFaqAnalyticsImpl;
    }

    public static StockTradingFaqAnalyticsImpl_Factory IsEnabledMessageCompanion(Provider<IAnalytics> provider) {
        int i = 2 % 2;
        StockTradingFaqAnalyticsImpl_Factory stockTradingFaqAnalyticsImpl_Factory = new StockTradingFaqAnalyticsImpl_Factory(provider);
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingFaqAnalyticsImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
