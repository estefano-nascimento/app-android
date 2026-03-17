package br.com.xpinc.stock.trading.simpletrading.di;

import br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderMultiplierFactory implements Factory<Double> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<StockTradingSimpleTradeFragment> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        Double dColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 75;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return dColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderMultiplierFactory(Provider<StockTradingSimpleTradeFragment> provider) {
        this.ColorUtils = provider;
    }

    private Double ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return Double.valueOf(ColorUtils(this.ColorUtils.get()));
        }
        Double.valueOf(ColorUtils(this.ColorUtils.get()));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderMultiplierFactory ColorUtils(Provider<StockTradingSimpleTradeFragment> provider) {
        int i = 2 % 2;
        StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderMultiplierFactory stockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderMultiplierFactory = new StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderMultiplierFactory(provider);
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderMultiplierFactory;
    }

    private static double ColorUtils(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        double dIsEnabledMessageCompanion = StockTradingSimpleTradeFragmentModule.IsEnabledMessageCompanion(stockTradingSimpleTradeFragment);
        int i4 = IsEnabledMessage + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return dIsEnabledMessageCompanion;
    }
}
