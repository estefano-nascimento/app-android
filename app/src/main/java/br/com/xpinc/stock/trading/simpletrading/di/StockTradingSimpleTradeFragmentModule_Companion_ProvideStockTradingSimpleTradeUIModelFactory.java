package br.com.xpinc.stock.trading.simpletrading.di;

import br.com.xpinc.stock.trading.simpletrading.di.StockTradingSimpleTradeFragmentModule;
import br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingSimpleTradeFragmentModule_Companion_ProvideStockTradingSimpleTradeUIModelFactory implements Factory<StockTradingSimpleTradeUIModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StockTradingSimpleTradeFragmentModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSimpleTradeUIModel stockTradingSimpleTradeUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingSimpleTradeUIModelIsEnabledMessageCompanion;
        }
        throw null;
    }

    private StockTradingSimpleTradeUIModel IsEnabledMessageCompanion() {
        StockTradingSimpleTradeUIModel stockTradingSimpleTradeUIModelColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            stockTradingSimpleTradeUIModelColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage);
            int i3 = 28 / 0;
        } else {
            stockTradingSimpleTradeUIModelColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage);
        }
        int i4 = IsEnabledMessageCompanion + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingSimpleTradeUIModelColorUtilsCompanion;
        }
        throw null;
    }

    private static StockTradingSimpleTradeUIModel ColorUtilsCompanion(StockTradingSimpleTradeFragmentModule.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSimpleTradeUIModel stockTradingSimpleTradeUIModel = (StockTradingSimpleTradeUIModel) Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 74 / 0;
        }
        return stockTradingSimpleTradeUIModel;
    }
}
