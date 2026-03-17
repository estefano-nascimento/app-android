package br.com.xpinc.stock.trading.stoptrading.di;

import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingStopTradeFragmentModule_ProvideStockTradingStopAnalyticsModelFactory implements Factory<StockTradingStopTradeAnalyticsModel> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static final StockTradingStopTradeFragmentModule_ProvideStockTradingStopAnalyticsModelFactory FlutterError = new StockTradingStopTradeFragmentModule_ProvideStockTradingStopAnalyticsModelFactory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeAnalyticsModelColorUtilsCompanion;
    }

    static {
        int i = ColorUtils + 77;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static StockTradingStopTradeAnalyticsModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModelColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return stockTradingStopTradeAnalyticsModelColorUtils;
        }
        throw null;
    }

    private static StockTradingStopTradeAnalyticsModel ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel = (StockTradingStopTradeAnalyticsModel) Preconditions.IsEnabledMessage(StockTradingStopTradeFragmentModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingStopTradeAnalyticsModel;
        }
        throw null;
    }

    public static StockTradingStopTradeFragmentModule_ProvideStockTradingStopAnalyticsModelFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StockTradingStopTradeFragmentModule_ProvideStockTradingStopAnalyticsModelFactory stockTradingStopTradeFragmentModule_ProvideStockTradingStopAnalyticsModelFactory = FlutterError;
        int i5 = i3 + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingStopTradeFragmentModule_ProvideStockTradingStopAnalyticsModelFactory;
        }
        throw null;
    }
}
