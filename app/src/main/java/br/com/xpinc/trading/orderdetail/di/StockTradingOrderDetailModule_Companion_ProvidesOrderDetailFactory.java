package br.com.xpinc.trading.orderdetail.di;

import br.com.xpinc.trading.orderdetail.di.StockTradingOrderDetailModule;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class StockTradingOrderDetailModule_Companion_ProvidesOrderDetailFactory implements Factory<StockTradingOrderDetailUIModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<StockTradingOrderDetailActivity> ColorUtils;
    private final StockTradingOrderDetailModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        StockTradingOrderDetailUIModel stockTradingOrderDetailUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = FlutterError + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return stockTradingOrderDetailUIModelIsEnabledMessageCompanion;
    }

    private StockTradingOrderDetailUIModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.ColorUtilsCompanion, this.ColorUtils.get());
        }
        FlutterError(this.ColorUtilsCompanion, this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTradingOrderDetailUIModel FlutterError(StockTradingOrderDetailModule.Companion companion, StockTradingOrderDetailActivity stockTradingOrderDetailActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel = (StockTradingOrderDetailUIModel) Preconditions.IsEnabledMessage(companion.FlutterError(stockTradingOrderDetailActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return stockTradingOrderDetailUIModel;
        }
        throw null;
    }
}
