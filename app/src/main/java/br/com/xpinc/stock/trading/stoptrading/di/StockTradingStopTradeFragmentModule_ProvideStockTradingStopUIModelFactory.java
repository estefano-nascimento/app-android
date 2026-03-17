package br.com.xpinc.stock.trading.stoptrading.di;

import br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel;
import br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingStopTradeFragmentModule_ProvideStockTradingStopUIModelFactory implements Factory<StockTradingStopTradeUIModel> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<StockTradingStopTradeFragment> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeUIModel stockTradingStopTradeUIModelColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
        return stockTradingStopTradeUIModelColorUtilsCompanion;
    }

    private StockTradingStopTradeFragmentModule_ProvideStockTradingStopUIModelFactory(Provider<StockTradingStopTradeFragment> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockTradingStopTradeUIModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.ColorUtilsCompanion.get());
        }
        ColorUtilsCompanion(this.ColorUtilsCompanion.get());
        throw null;
    }

    public static StockTradingStopTradeFragmentModule_ProvideStockTradingStopUIModelFactory IsEnabledMessage(Provider<StockTradingStopTradeFragment> provider) {
        int i = 2 % 2;
        StockTradingStopTradeFragmentModule_ProvideStockTradingStopUIModelFactory stockTradingStopTradeFragmentModule_ProvideStockTradingStopUIModelFactory = new StockTradingStopTradeFragmentModule_ProvideStockTradingStopUIModelFactory(provider);
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingStopTradeFragmentModule_ProvideStockTradingStopUIModelFactory;
    }

    private static StockTradingStopTradeUIModel ColorUtilsCompanion(StockTradingStopTradeFragment stockTradingStopTradeFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeUIModel stockTradingStopTradeUIModel = (StockTradingStopTradeUIModel) Preconditions.IsEnabledMessage(StockTradingStopTradeFragmentModule.ColorUtils(stockTradingStopTradeFragment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingStopTradeUIModel;
        }
        throw null;
    }
}
