package br.com.xpinc.stock.trading.simpletrading.di;

import br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderQuantityFactory implements Factory<Double> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<StockTradingSimpleTradeFragment> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double dIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return dIsEnabledMessage;
    }

    private StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderQuantityFactory(Provider<StockTradingSimpleTradeFragment> provider) {
        this.ColorUtils = provider;
    }

    private Double IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double dValueOf = Double.valueOf(IsEnabledMessage(this.ColorUtils.get()));
        int i4 = ColorUtilsCompanion + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return dValueOf;
    }

    public static StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderQuantityFactory FlutterError(Provider<StockTradingSimpleTradeFragment> provider) {
        int i = 2 % 2;
        StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderQuantityFactory stockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderQuantityFactory = new StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderQuantityFactory(provider);
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 62 / 0;
        }
        return stockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderQuantityFactory;
    }

    private static double IsEnabledMessage(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return StockTradingSimpleTradeFragmentModule.IsEnabledMessage(stockTradingSimpleTradeFragment);
        }
        StockTradingSimpleTradeFragmentModule.IsEnabledMessage(stockTradingSimpleTradeFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
