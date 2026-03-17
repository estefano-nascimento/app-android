package br.com.xpinc.stock.trading.stoptrading.di;

import br.com.xpinc.stock.trading.stoptrading.di.StockTradingStopTradeFragmentModule;
import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingStopTradeFragmentModule_Companion_ProvideStockTradingStopAnalyticsModelFactory implements Factory<StockTradingStopTradeAnalyticsModel> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final StockTradingStopTradeFragmentModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingStopTradeAnalyticsModelColorUtilsCompanion;
        }
        throw null;
    }

    private StockTradingStopTradeAnalyticsModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModelColorUtils = ColorUtils(this.FlutterError);
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeAnalyticsModelColorUtils;
    }

    private static StockTradingStopTradeAnalyticsModel ColorUtils(StockTradingStopTradeFragmentModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel = (StockTradingStopTradeAnalyticsModel) objIsEnabledMessage;
        int i4 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeAnalyticsModel;
    }
}
