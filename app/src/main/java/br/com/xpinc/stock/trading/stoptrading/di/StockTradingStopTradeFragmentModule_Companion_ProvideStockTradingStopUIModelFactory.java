package br.com.xpinc.stock.trading.stoptrading.di;

import br.com.xpinc.stock.trading.stoptrading.di.StockTradingStopTradeFragmentModule;
import br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel;
import br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingStopTradeFragmentModule_Companion_ProvideStockTradingStopUIModelFactory implements Factory<StockTradingStopTradeUIModel> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final StockTradingStopTradeFragmentModule.Companion ColorUtils;
    private final Provider<StockTradingStopTradeFragment> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeUIModel stockTradingStopTradeUIModelIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingStopTradeUIModelIsEnabledMessage;
        }
        throw null;
    }

    private StockTradingStopTradeUIModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.ColorUtils, this.ColorUtilsCompanion.get());
        }
        int i3 = 25 / 0;
        return ColorUtils(this.ColorUtils, this.ColorUtilsCompanion.get());
    }

    private static StockTradingStopTradeUIModel ColorUtils(StockTradingStopTradeFragmentModule.Companion companion, StockTradingStopTradeFragment stockTradingStopTradeFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeUIModel stockTradingStopTradeUIModel = (StockTradingStopTradeUIModel) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(stockTradingStopTradeFragment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingStopTradeUIModel;
        }
        throw null;
    }
}
