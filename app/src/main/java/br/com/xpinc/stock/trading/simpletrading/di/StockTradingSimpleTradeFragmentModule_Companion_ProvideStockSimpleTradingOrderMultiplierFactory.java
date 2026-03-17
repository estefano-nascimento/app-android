package br.com.xpinc.stock.trading.simpletrading.di;

import br.com.xpinc.stock.trading.simpletrading.di.StockTradingSimpleTradeFragmentModule;
import br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingSimpleTradeFragmentModule_Companion_ProvideStockSimpleTradingOrderMultiplierFactory implements Factory<Double> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final StockTradingSimpleTradeFragmentModule.Companion IsEnabledMessage;
    private final Provider<StockTradingSimpleTradeFragment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double dFlutterError = FlutterError();
        int i4 = FlutterError + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return dFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Double FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double dValueOf = Double.valueOf(IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get()));
        int i4 = FlutterError + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return dValueOf;
    }

    private static double IsEnabledMessage(StockTradingSimpleTradeFragmentModule.Companion companion, StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        double dColorUtilsCompanion = companion.ColorUtilsCompanion(stockTradingSimpleTradeFragment);
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
        int i5 = ColorUtilsCompanion + 51;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return dColorUtilsCompanion;
    }
}
