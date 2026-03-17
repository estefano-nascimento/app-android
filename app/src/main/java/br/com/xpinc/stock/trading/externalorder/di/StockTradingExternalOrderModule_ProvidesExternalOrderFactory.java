package br.com.xpinc.stock.trading.externalorder.di;

import br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderUIModel;
import br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingExternalOrderModule_ProvidesExternalOrderFactory implements Factory<StockTradingExternalOrderUIModel> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<StockTradingExternalOrderActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        StockTradingExternalOrderUIModel stockTradingExternalOrderUIModelIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingExternalOrderUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 14 / 0;
        } else {
            stockTradingExternalOrderUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingExternalOrderUIModelIsEnabledMessageCompanion;
        }
        throw null;
    }

    private StockTradingExternalOrderModule_ProvidesExternalOrderFactory(Provider<StockTradingExternalOrderActivity> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private StockTradingExternalOrderUIModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingExternalOrderUIModel stockTradingExternalOrderUIModelIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingExternalOrderUIModelIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTradingExternalOrderModule_ProvidesExternalOrderFactory ColorUtilsCompanion(Provider<StockTradingExternalOrderActivity> provider) {
        int i = 2 % 2;
        StockTradingExternalOrderModule_ProvidesExternalOrderFactory stockTradingExternalOrderModule_ProvidesExternalOrderFactory = new StockTradingExternalOrderModule_ProvidesExternalOrderFactory(provider);
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 56 / 0;
        }
        return stockTradingExternalOrderModule_ProvidesExternalOrderFactory;
    }

    private static StockTradingExternalOrderUIModel IsEnabledMessage(StockTradingExternalOrderActivity stockTradingExternalOrderActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingExternalOrderUIModel stockTradingExternalOrderUIModel = (StockTradingExternalOrderUIModel) Preconditions.IsEnabledMessage(StockTradingExternalOrderModule.FlutterError(stockTradingExternalOrderActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingExternalOrderUIModel;
    }
}
