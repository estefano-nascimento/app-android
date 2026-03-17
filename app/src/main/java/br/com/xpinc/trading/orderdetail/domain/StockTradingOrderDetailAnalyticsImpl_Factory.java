package br.com.xpinc.trading.orderdetail.domain;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderDetailAnalyticsImpl_Factory implements Factory<StockTradingOrderDetailAnalyticsImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IAnalytics> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private StockTradingOrderDetailAnalyticsImpl_Factory(Provider<IAnalytics> provider) {
        this.ColorUtils = provider;
    }

    private StockTradingOrderDetailAnalyticsImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        StockTradingOrderDetailAnalyticsImpl stockTradingOrderDetailAnalyticsImpl = new StockTradingOrderDetailAnalyticsImpl(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderDetailAnalyticsImpl;
    }

    public static StockTradingOrderDetailAnalyticsImpl_Factory ColorUtilsCompanion(Provider<IAnalytics> provider) {
        int i = 2 % 2;
        StockTradingOrderDetailAnalyticsImpl_Factory stockTradingOrderDetailAnalyticsImpl_Factory = new StockTradingOrderDetailAnalyticsImpl_Factory(provider);
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingOrderDetailAnalyticsImpl_Factory;
        }
        throw null;
    }
}
