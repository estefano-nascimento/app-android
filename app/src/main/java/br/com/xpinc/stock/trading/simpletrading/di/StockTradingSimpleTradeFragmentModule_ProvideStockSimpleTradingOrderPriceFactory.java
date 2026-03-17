package br.com.xpinc.stock.trading.simpletrading.di;

import br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderPriceFactory implements Factory<Double> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<StockTradingSimpleTradeFragment> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double dIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return dIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderPriceFactory(Provider<StockTradingSimpleTradeFragment> provider) {
        this.FlutterError = provider;
    }

    private Double IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Double.valueOf(ColorUtilsCompanion(this.FlutterError.get()));
            throw null;
        }
        Double dValueOf = Double.valueOf(ColorUtilsCompanion(this.FlutterError.get()));
        int i3 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return dValueOf;
        }
        throw null;
    }

    public static StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderPriceFactory FlutterError(Provider<StockTradingSimpleTradeFragment> provider) {
        int i = 2 % 2;
        StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderPriceFactory stockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderPriceFactory = new StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderPriceFactory(provider);
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingOrderPriceFactory;
        }
        throw null;
    }

    private static double ColorUtilsCompanion(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        double dColorUtils = StockTradingSimpleTradeFragmentModule.ColorUtils(stockTradingSimpleTradeFragment);
        int i4 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return dColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
