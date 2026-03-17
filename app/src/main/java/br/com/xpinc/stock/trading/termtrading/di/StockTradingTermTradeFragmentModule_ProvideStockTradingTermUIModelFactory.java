package br.com.xpinc.stock.trading.termtrading.di;

import br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel;
import br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingTermTradeFragmentModule_ProvideStockTradingTermUIModelFactory implements Factory<StockTradingTermTradeUIModel> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<StockTradingTermTradeFragment> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeUIModel stockTradingTermTradeUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingTermTradeUIModelIsEnabledMessageCompanion;
    }

    private StockTradingTermTradeFragmentModule_ProvideStockTradingTermUIModelFactory(Provider<StockTradingTermTradeFragment> provider) {
        this.ColorUtils = provider;
    }

    private StockTradingTermTradeUIModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeUIModel stockTradingTermTradeUIModelIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingTermTradeUIModelIsEnabledMessage;
    }

    public static StockTradingTermTradeFragmentModule_ProvideStockTradingTermUIModelFactory FlutterError(Provider<StockTradingTermTradeFragment> provider) {
        int i = 2 % 2;
        StockTradingTermTradeFragmentModule_ProvideStockTradingTermUIModelFactory stockTradingTermTradeFragmentModule_ProvideStockTradingTermUIModelFactory = new StockTradingTermTradeFragmentModule_ProvideStockTradingTermUIModelFactory(provider);
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 8 / 0;
        }
        return stockTradingTermTradeFragmentModule_ProvideStockTradingTermUIModelFactory;
    }

    private static StockTradingTermTradeUIModel IsEnabledMessage(StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeUIModel stockTradingTermTradeUIModel = (StockTradingTermTradeUIModel) Preconditions.IsEnabledMessage(StockTradingTermTradeFragmentModule.IsEnabledMessageCompanion(stockTradingTermTradeFragment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingTermTradeUIModel;
    }
}
