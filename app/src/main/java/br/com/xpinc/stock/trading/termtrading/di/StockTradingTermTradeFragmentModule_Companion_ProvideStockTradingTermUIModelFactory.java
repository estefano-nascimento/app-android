package br.com.xpinc.stock.trading.termtrading.di;

import br.com.xpinc.stock.trading.termtrading.di.StockTradingTermTradeFragmentModule;
import br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel;
import br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class StockTradingTermTradeFragmentModule_Companion_ProvideStockTradingTermUIModelFactory implements Factory<StockTradingTermTradeUIModel> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final StockTradingTermTradeFragmentModule.Companion IsEnabledMessage;
    private final Provider<StockTradingTermTradeFragment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeUIModel stockTradingTermTradeUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingTermTradeUIModelIsEnabledMessageCompanion;
        }
        throw null;
    }

    private StockTradingTermTradeUIModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTradingTermTradeUIModel stockTradingTermTradeUIModelIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        int i3 = ColorUtilsCompanion + 19;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 2 / 0;
        }
        return stockTradingTermTradeUIModelIsEnabledMessage;
    }

    private static StockTradingTermTradeUIModel IsEnabledMessage(StockTradingTermTradeFragmentModule.Companion companion, StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeUIModel stockTradingTermTradeUIModel = (StockTradingTermTradeUIModel) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(stockTradingTermTradeFragment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 81;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingTermTradeUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
