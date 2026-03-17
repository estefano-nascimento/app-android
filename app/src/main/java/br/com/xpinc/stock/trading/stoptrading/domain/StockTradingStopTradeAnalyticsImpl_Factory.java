package br.com.xpinc.stock.trading.stoptrading.domain;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingStopTradeAnalyticsImpl_Factory implements Factory<StockTradingStopTradeAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<IAnalytics> FlutterError;
    private final Provider<StockTradingStopTradeAnalyticsModel> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImplFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeAnalyticsImplFlutterError;
    }

    private StockTradingStopTradeAnalyticsImpl_Factory(Provider<IAnalytics> provider, Provider<StockTradingStopTradeAnalyticsModel> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private StockTradingStopTradeAnalyticsImpl FlutterError() {
        int i = 2 % 2;
        StockTradingStopTradeAnalyticsImpl stockTradingStopTradeAnalyticsImpl = new StockTradingStopTradeAnalyticsImpl(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingStopTradeAnalyticsImpl;
    }

    public static StockTradingStopTradeAnalyticsImpl_Factory ColorUtils(Provider<IAnalytics> provider, Provider<StockTradingStopTradeAnalyticsModel> provider2) {
        int i = 2 % 2;
        StockTradingStopTradeAnalyticsImpl_Factory stockTradingStopTradeAnalyticsImpl_Factory = new StockTradingStopTradeAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingStopTradeAnalyticsImpl_Factory;
    }
}
