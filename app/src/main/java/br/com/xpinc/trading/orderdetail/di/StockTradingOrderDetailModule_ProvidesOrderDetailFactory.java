package br.com.xpinc.trading.orderdetail.di;

import br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderDetailModule_ProvidesOrderDetailFactory implements Factory<StockTradingOrderDetailUIModel> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<StockTradingOrderDetailActivity> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        StockTradingOrderDetailUIModel stockTradingOrderDetailUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return stockTradingOrderDetailUIModelIsEnabledMessageCompanion;
    }

    private StockTradingOrderDetailModule_ProvidesOrderDetailFactory(Provider<StockTradingOrderDetailActivity> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private StockTradingOrderDetailUIModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailUIModel stockTradingOrderDetailUIModelIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion.get());
        int i4 = FlutterError + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderDetailUIModelIsEnabledMessage;
    }

    public static StockTradingOrderDetailModule_ProvidesOrderDetailFactory IsEnabledMessageCompanion(Provider<StockTradingOrderDetailActivity> provider) {
        int i = 2 % 2;
        StockTradingOrderDetailModule_ProvidesOrderDetailFactory stockTradingOrderDetailModule_ProvidesOrderDetailFactory = new StockTradingOrderDetailModule_ProvidesOrderDetailFactory(provider);
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 21 / 0;
        }
        return stockTradingOrderDetailModule_ProvidesOrderDetailFactory;
    }

    private static StockTradingOrderDetailUIModel IsEnabledMessage(StockTradingOrderDetailActivity stockTradingOrderDetailActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(StockTradingOrderDetailModule.FlutterError(stockTradingOrderDetailActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel = (StockTradingOrderDetailUIModel) objIsEnabledMessage;
        int i4 = FlutterError + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingOrderDetailUIModel;
        }
        obj.hashCode();
        throw null;
    }
}
