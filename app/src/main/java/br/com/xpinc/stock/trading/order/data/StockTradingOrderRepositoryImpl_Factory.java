package br.com.xpinc.stock.trading.order.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderRepositoryImpl_Factory implements Factory<StockTradingOrderRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<StockTradingOrderService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderRepositoryImpl stockTradingOrderRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingOrderRepositoryImplIsEnabledMessageCompanion;
        }
        throw null;
    }

    private StockTradingOrderRepositoryImpl_Factory(Provider<StockTradingOrderService> provider) {
        this.ColorUtils = provider;
    }

    private StockTradingOrderRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockTradingOrderRepositoryImpl stockTradingOrderRepositoryImpl = new StockTradingOrderRepositoryImpl(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTradingOrderRepositoryImpl_Factory ColorUtils(Provider<StockTradingOrderService> provider) {
        int i = 2 % 2;
        StockTradingOrderRepositoryImpl_Factory stockTradingOrderRepositoryImpl_Factory = new StockTradingOrderRepositoryImpl_Factory(provider);
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 8 / 0;
        }
        return stockTradingOrderRepositoryImpl_Factory;
    }
}
