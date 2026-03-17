package br.com.xpinc.stock.trading.simpletrading.di;

import br.com.xpinc.stock.trading.simpletrading.di.StockTradingSimpleTradeFragmentModule;
import br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingSimpleTradeFragmentModule_Companion_ProvideStockSimpleTradingOrderPriceFactory implements Factory<Double> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<StockTradingSimpleTradeFragment> ColorUtilsCompanion;
    private final StockTradingSimpleTradeFragmentModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double dFlutterError = FlutterError();
        int i4 = ColorUtils + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return dFlutterError;
        }
        throw null;
    }

    private Double FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return Double.valueOf(ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get()));
        }
        Double.valueOf(ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get()));
        throw null;
    }

    private static double ColorUtils(StockTradingSimpleTradeFragmentModule.Companion companion, StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return companion.ColorUtils(stockTradingSimpleTradeFragment);
        }
        companion.ColorUtils(stockTradingSimpleTradeFragment);
        throw null;
    }
}
