package br.com.xpinc.stock.trading.simpletrading.di;

import br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingStockTypeFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<StockTradingSimpleTradeFragment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingStockTypeFactory(Provider<StockTradingSimpleTradeFragment> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.IsEnabledMessageCompanion.get());
        }
        IsEnabledMessage(this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingStockTypeFactory IsEnabledMessageCompanion(Provider<StockTradingSimpleTradeFragment> provider) {
        int i = 2 % 2;
        StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingStockTypeFactory stockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingStockTypeFactory = new StockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingStockTypeFactory(provider);
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingSimpleTradeFragmentModule_ProvideStockSimpleTradingStockTypeFactory;
    }

    private static String IsEnabledMessage(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(StockTradingSimpleTradeFragmentModule.FlutterError(stockTradingSimpleTradeFragment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        int i5 = ColorUtilsCompanion + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 60 / 0;
        }
        return str;
    }
}
