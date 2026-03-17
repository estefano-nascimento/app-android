package br.com.xpinc.stock.trading.order.data.sse;

import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingSSEOrderRepositoryImpl_Factory implements Factory<StockTradingSSEOrderRepositoryImpl> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<StockTradingSSEOrderService> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSSEOrderRepositoryImpl stockTradingSSEOrderRepositoryImplIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingSSEOrderRepositoryImplIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingSSEOrderRepositoryImpl_Factory(Provider<StockTradingSSEOrderService> provider, Provider<CustomerCache> provider2) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private StockTradingSSEOrderRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingSSEOrderRepositoryImpl stockTradingSSEOrderRepositoryImpl = new StockTradingSSEOrderRepositoryImpl(this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingSSEOrderRepositoryImpl;
    }

    public static StockTradingSSEOrderRepositoryImpl_Factory ColorUtils(Provider<StockTradingSSEOrderService> provider, Provider<CustomerCache> provider2) {
        int i = 2 % 2;
        StockTradingSSEOrderRepositoryImpl_Factory stockTradingSSEOrderRepositoryImpl_Factory = new StockTradingSSEOrderRepositoryImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 34 / 0;
        }
        return stockTradingSSEOrderRepositoryImpl_Factory;
    }
}
