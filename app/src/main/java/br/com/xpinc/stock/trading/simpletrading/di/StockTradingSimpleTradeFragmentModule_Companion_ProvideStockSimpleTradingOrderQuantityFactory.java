package br.com.xpinc.stock.trading.simpletrading.di;

import br.com.xpinc.stock.trading.simpletrading.di.StockTradingSimpleTradeFragmentModule;
import br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingSimpleTradeFragmentModule_Companion_ProvideStockSimpleTradingOrderQuantityFactory implements Factory<Double> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final StockTradingSimpleTradeFragmentModule.Companion FlutterError;
    private final Provider<StockTradingSimpleTradeFragment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        Double dFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return dFlutterError;
        }
        throw null;
    }

    private Double FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double dValueOf = Double.valueOf(ColorUtils(this.FlutterError, this.IsEnabledMessageCompanion.get()));
        int i4 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return dValueOf;
    }

    private static double ColorUtils(StockTradingSimpleTradeFragmentModule.Companion companion, StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            companion.FlutterError(stockTradingSimpleTradeFragment);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double dFlutterError = companion.FlutterError(stockTradingSimpleTradeFragment);
        int i3 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return dFlutterError;
    }
}
