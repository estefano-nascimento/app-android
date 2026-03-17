package br.com.xpinc.stock.trading.externalorder.di;

import br.com.xpinc.stock.trading.externalorder.di.StockTradingExternalOrderModule;
import br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderUIModel;
import br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingExternalOrderModule_Companion_ProvidesExternalOrderFactory implements Factory<StockTradingExternalOrderUIModel> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final StockTradingExternalOrderModule.Companion FlutterError;
    private final Provider<StockTradingExternalOrderActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingExternalOrderUIModel stockTradingExternalOrderUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return stockTradingExternalOrderUIModelIsEnabledMessageCompanion;
    }

    private StockTradingExternalOrderUIModel IsEnabledMessageCompanion() {
        StockTradingExternalOrderUIModel stockTradingExternalOrderUIModelIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingExternalOrderUIModelIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.IsEnabledMessageCompanion.get());
            int i3 = 12 / 0;
        } else {
            stockTradingExternalOrderUIModelIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.IsEnabledMessageCompanion.get());
        }
        int i4 = ColorUtils + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingExternalOrderUIModelIsEnabledMessage;
    }

    private static StockTradingExternalOrderUIModel IsEnabledMessage(StockTradingExternalOrderModule.Companion companion, StockTradingExternalOrderActivity stockTradingExternalOrderActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingExternalOrderUIModel stockTradingExternalOrderUIModel = (StockTradingExternalOrderUIModel) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(stockTradingExternalOrderActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingExternalOrderUIModel;
    }
}
