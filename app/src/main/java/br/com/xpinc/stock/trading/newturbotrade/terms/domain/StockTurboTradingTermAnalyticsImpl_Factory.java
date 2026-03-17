package br.com.xpinc.stock.trading.newturbotrade.terms.domain;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTurboTradingTermAnalyticsImpl_Factory implements Factory<StockTurboTradingTermAnalyticsImpl> {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private final Provider<String> ColorUtils;
    private final Provider<IAnalytics> ColorUtilsCompanion;
    private final Provider<StockTurboTradingTermActivity> FlutterError;
    private final Provider<IAnalyticsCache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingTermAnalyticsImpl stockTurboTradingTermAnalyticsImplFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 69;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stockTurboTradingTermAnalyticsImplFlutterError;
    }

    private StockTurboTradingTermAnalyticsImpl_Factory(Provider<IAnalytics> provider, Provider<StockTurboTradingTermActivity> provider2, Provider<IAnalyticsCache> provider3, Provider<String> provider4) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtils = provider4;
    }

    private StockTurboTradingTermAnalyticsImpl FlutterError() {
        int i = 2 % 2;
        StockTurboTradingTermAnalyticsImpl stockTurboTradingTermAnalyticsImpl = new StockTurboTradingTermAnalyticsImpl(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 117;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 18 / 0;
        }
        return stockTurboTradingTermAnalyticsImpl;
    }

    public static StockTurboTradingTermAnalyticsImpl_Factory ColorUtilsCompanion(Provider<IAnalytics> provider, Provider<StockTurboTradingTermActivity> provider2, Provider<IAnalyticsCache> provider3, Provider<String> provider4) {
        int i = 2 % 2;
        StockTurboTradingTermAnalyticsImpl_Factory stockTurboTradingTermAnalyticsImpl_Factory = new StockTurboTradingTermAnalyticsImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessageCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return stockTurboTradingTermAnalyticsImpl_Factory;
    }
}
